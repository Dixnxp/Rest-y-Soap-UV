from wsgiref.simple_server import make_server
from soap.server.soap_app import wsgi_application

if __name__ == '__main__':
    """
    Punto de entrada para iniciar el servidor de desarrollo.
    """
    host = '127.0.0.1'
    port = 8000
    
    print(f"Iniciando servidor en http://{host}:{port}")
    print(f"WSDL disponible en: http://{host}:{port}/?wsdl")
    
    server = make_server(host, port, wsgi_application)
    server.serve_forever()