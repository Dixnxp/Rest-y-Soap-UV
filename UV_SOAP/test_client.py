import requests

# 1. URL de tu servidor SOAP
url = "http://127.0.0.1:8000/"

# 2. Encabezados (Headers) - Esto es lo que Postman no está enviando bien
headers = {
    "Content-Type": "text/xml; charset=utf-8"
}

# 3. Cuerpo (Body) de la petición XML
#    ¡IMPORTANTE! Cambia los valores de usuario_id y programa_id a unos que SÍ existan en tu DB.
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

# 4. Enviar la petición
try:
    print("Enviando petición a", url)
    response = requests.post(url, data=xml_body.encode('utf-8'), headers=headers)

    # 5. Imprimir el resultado
    print("\n--- Respuesta del Servidor ---")
    print("Código de Estado:", response.status_code)
    print("Contenido:")
    print(response.text)

except requests.exceptions.ConnectionError as e:
    print("\n--- ERROR ---")
    print("No se pudo conectar al servidor. ¿Estás seguro de que 'python run_server.py' está corriendo?")
    print(e)

