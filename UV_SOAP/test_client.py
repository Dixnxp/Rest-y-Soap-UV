import requests

url = "http://127.0.0.1:8000/"

headers = {
    "Content-Type": "text/xml; charset=utf-8"
}

xml_body = """
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:univer="univer.uv.mx">
   <soapenv:Header/>
   <soapenv:Body>
      <univer:create_matricula>
         <univer:usuario_id>2</univer:usuario_id>
         <univer:programa_id>1</univer:programa_id>
         <univer:estatus>ACTIVA</univer:estatus>
      </univer:create_matricula>
   </soapenv:Body>
</soapenv:Envelope>
"""

try:
    print("Enviando petición a", url)
    response = requests.post(url, data=xml_body.encode('utf-8'), headers=headers)

    print("\n--- Respuesta del Servidor ---")
    print("Código de Estado:", response.status_code)
    print("Contenido:")
    print(response.text)

except requests.exceptions.ConnectionError as e:
    print("\n--- ERROR ---")
    print("No se pudo conectar al servidor. ¿Estás seguro de que 'python run_server.py' está corriendo?")
    print(e)

