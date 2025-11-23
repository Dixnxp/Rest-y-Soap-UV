from spyne import Application
from spyne.protocol.soap import Soap11
from spyne.server.wsgi import WsgiApplication
# Importar los modelos asegura que se registren en la metadata de la Base
from .matricula_service import MatriculaService
from . import matricula_model, usuario_model, programa_academico_model # Importamos los 3 modelos
from config.database import engine, Base

# Crea TODAS las tablas registradas en la Base compartida
Base.metadata.create_all(bind=engine)

application = Application([
    MatriculaService
],
    tns='univer.uv.mx',
    in_protocol=Soap11(validator='lxml'),
    out_protocol=Soap11()
)

# Envuelve la aplicación Spyne en una interfaz WSGI estándar
wsgi_application = WsgiApplication(application)
