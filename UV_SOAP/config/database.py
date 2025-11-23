from sqlalchemy import create_engine
from sqlalchemy.orm import sessionmaker
from sqlalchemy.ext.declarative import declarative_base
from .db_config import DB_CONFIG

# Construir la URL de conexión para SQLAlchemy
SQLALCHEMY_DATABASE_URL = (
    f"mysql+mysqlconnector://{DB_CONFIG['user']}:{DB_CONFIG['password']}"
    f"@{DB_CONFIG['host']}/{DB_CONFIG['database']}"
)

engine = create_engine(SQLALCHEMY_DATABASE_URL)

# SessionLocal será la clase que usaremos para crear instancias de sesión de base de datos
SessionLocal = sessionmaker(autocommit=False, autoflush=False, bind=engine)

# Base declarativa compartida para todos los modelos
Base = declarative_base()