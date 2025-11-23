from sqlalchemy import Column, BigInteger
from sqlalchemy.orm import relationship
from config.database import Base # Importar la Base compartida

class ProgramaAcademico(Base):
    __tablename__ = 'PROGRAMAS_ACADEMICOS'
    id_programa = Column(BigInteger, primary_key=True) # Nombre corregido
    matriculas = relationship("Matricula", back_populates="programa_academico")