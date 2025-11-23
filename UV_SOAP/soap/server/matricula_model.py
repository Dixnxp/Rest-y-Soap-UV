from sqlalchemy import Column, Integer, DateTime, Enum as SQLAlchemyEnum, ForeignKey, BigInteger
from sqlalchemy.orm import relationship
from datetime import datetime
import enum
from config.database import Base # Importar la Base compartida

# 1. Enum para el estatus de la inscripción
class EstatusInscripcion(enum.Enum):
    ACTIVA = "ACTIVA"
    FINALIZADA = "FINALIZADA"
    CANCELADA = "CANCELADA"

# 2. Modelo de la Matrícula
class Matricula(Base):
    __tablename__ = 'MATRICULAS'

    idMatricula = Column(Integer, primary_key=True, autoincrement=True)
    fechaInscripcion = Column(DateTime, default=datetime.utcnow)
    estatus = Column(SQLAlchemyEnum(EstatusInscripcion), nullable=False)

    # Relaciones (Muchos a 1)
    estudiante_id = Column(BigInteger, ForeignKey('USUARIOS.id_usuario'), nullable=False) # Apunta a id_usuario
    programa_id = Column(BigInteger, ForeignKey('PROGRAMAS_ACADEMICOS.id_programa'), nullable=False) # Apunta a id_programa

    usuario = relationship("Usuario", back_populates="matriculas")
    programa_academico = relationship("ProgramaAcademico", back_populates="matriculas")