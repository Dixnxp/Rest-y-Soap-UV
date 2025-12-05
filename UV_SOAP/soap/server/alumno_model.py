from sqlalchemy import Column, Integer, String
from config.database import Base

class Alumno(Base):
    __tablename__ = "alumnos"

    id = Column(Integer, primary_key=True, index=True)
    matricula = Column(String(20), unique=True, index=True)
    nombre = Column(String(100))
    apellido_paterno = Column(String(100))
    apellido_materno = Column(String(100))
    carrera = Column(String(100))
    semestre = Column(Integer)
