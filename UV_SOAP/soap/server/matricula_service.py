from spyne import Application, rpc, ServiceBase, Integer, Unicode, Iterable, DateTime
from spyne.protocol.soap import Soap11
from spyne.server.wsgi import WsgiApplication
from sqlalchemy import create_engine
from sqlalchemy.orm import sessionmaker
from sqlalchemy.exc import IntegrityError
from .matricula_model import Matricula, EstatusInscripcion, Base
from config.database import SessionLocal

class MatriculaService(ServiceBase):
    @rpc(Integer, Integer, Unicode, _returns=Integer)
    def create_matricula(ctx, usuario_id, programa_id, estatus):
        session = SessionLocal()
        try:
            # Validar que el estatus sea uno de los valores permitidos
            if estatus.upper() not in EstatusInscripcion.__members__:
                raise ValueError(f"Estatus '{estatus}' no es válido. Use uno de: {list(EstatusInscripcion.__members__.keys())}")

            estatus_enum = EstatusInscripcion[estatus.upper()]
            nueva_matricula = Matricula(
                estudiante_id=usuario_id,
                programa_id=programa_id,
                estatus=estatus_enum
            )
            session.add(nueva_matricula)
            session.commit()
            session.refresh(nueva_matricula)
            return nueva_matricula.idMatricula
        # CAPTURAR PRIMERO LA EXCEPCIÓN ESPECÍFICA
        except IntegrityError:
            session.rollback() # Deshace la transacción fallida
            # Lanza una excepción que Spyne puede entender y mostrar al cliente
            raise ValueError("Error de integridad: El usuario_id o programa_id no existe en la base de datos.")
        except Exception as e:
            session.rollback()
            raise ValueError(f"Ocurrió un error inesperado: {e}") # Lanza un error más informativo
        finally:
            session.close()

    @rpc(Integer, _returns=Unicode)
    def get_matricula_status(ctx, idMatricula):
        session = SessionLocal()
        try:
            matricula = session.query(Matricula).filter(Matricula.idMatricula == idMatricula).first()
            if matricula:
                return matricula.estatus.value
            return "Matricula no encontrada"
        finally:
            session.close()

    @rpc(Integer, Unicode, _returns=Unicode)
    def update_matricula_status(ctx, idMatricula, nuevo_estatus):
        session = SessionLocal()
        try:
            # Validar que el estatus sea uno de los valores permitidos
            if nuevo_estatus.upper() not in EstatusInscripcion.__members__:
                raise ValueError(f"Estatus '{nuevo_estatus}' no es válido. Use uno de: {list(EstatusInscripcion.__members__.keys())}")

            matricula = session.query(Matricula).filter(Matricula.idMatricula == idMatricula).first()
            if matricula:
                matricula.estatus = EstatusInscripcion[nuevo_estatus.upper()]
                session.commit()
                return "Estatus actualizado"
            return "Matricula no encontrada"
        except (ValueError, KeyError):
            # Si el estatus no es válido, EstatusInscripcion[key] lanzará un KeyError.
            # Lo capturamos y devolvemos un error claro al cliente.
            session.rollback()
            raise ValueError(f"Estatus '{nuevo_estatus}' no es válido.")
        finally:
            session.close()