from sqlalchemy import Column, BigInteger
from sqlalchemy.orm import relationship
from config.database import Base # Importar la Base compartida

class Usuario(Base):
    __tablename__ = 'USUARIOS'
    id_usuario = Column(BigInteger, primary_key=True)
    matriculas = relationship("Matricula", back_populates="usuario")