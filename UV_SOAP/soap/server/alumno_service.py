from spyne import rpc, ServiceBase, Integer, Unicode, Iterable
from sqlalchemy.exc import IntegrityError
from .alumno_model import Alumno
from config.database import SessionLocal

class AlumnoService(ServiceBase):
    @rpc(Unicode, Unicode, Unicode, Unicode, Unicode, Integer, _returns=Unicode)
    def crear_alumno(ctx, matricula, nombre, apellido_paterno, apellido_materno, carrera, semestre):
        session = SessionLocal()
        try:
            nuevo_alumno = Alumno(
                matricula=matricula,
                nombre=nombre,
                apellido_paterno=apellido_paterno,
                apellido_materno=apellido_materno,
                carrera=carrera,
                semestre=semestre
            )
            session.add(nuevo_alumno)
            session.commit()
            return f"Alumno con matrícula {matricula} registrado exitosamente."
        except IntegrityError:
            session.rollback()
            return "Error: La matrícula ya existe."
        except Exception as e:
            session.rollback()
            return f"Error: {str(e)}"
        finally:
            session.close()

    @rpc(Unicode, Unicode, Unicode, Unicode, Unicode, Integer, _returns=Unicode)
    def editar_alumno(ctx, matricula, nombre, apellido_paterno, apellido_materno, carrera, semestre):
        session = SessionLocal()
        try:
            alumno_existente = session.query(Alumno).filter(Alumno.matricula == matricula).first()
            
            if not alumno_existente:
                return "Error: Alumno no encontrado para editar."

            session.delete(alumno_existente)
            session.commit()
            nuevo_alumno = Alumno(
                matricula=matricula,
                nombre=nombre,
                apellido_paterno=apellido_paterno,
                apellido_materno=apellido_materno,
                carrera=carrera,
                semestre=semestre
            )
            session.add(nuevo_alumno)
            session.commit()
            
            return f"Alumno con matrícula {matricula} editado exitosamente (Recreado)."
        except Exception as e:
            session.rollback()
            return f"Error al editar: {str(e)}"
        finally:
            session.close()

    @rpc(Unicode, _returns=Unicode)
    def consultar_alumno(ctx, matricula):
        session = SessionLocal()
        try:
            alumno = session.query(Alumno).filter(Alumno.matricula == matricula).first()
            if alumno:
                return f"Encontrado: {alumno.nombre} {alumno.apellido_paterno} - {alumno.carrera}"
            return "Alumno no encontrado."
        finally:
            session.close()
