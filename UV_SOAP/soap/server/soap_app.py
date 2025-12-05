from spyne import Application
from spyne.protocol.soap import Soap11
from spyne.server.wsgi import WsgiApplication
from .matricula_service import MatriculaService
from .alumno_service import AlumnoService
from . import matricula_model, usuario_model, programa_academico_model, alumno_model # Importamos los modelos

from config.database import engine, Base

Base.metadata.create_all(bind=engine)

application = Application([
    MatriculaService,
    AlumnoService
],
    tns='univer.uv.mx',
    in_protocol=Soap11(validator='lxml'),
    out_protocol=Soap11()
)

wsgi_application = WsgiApplication(application)
