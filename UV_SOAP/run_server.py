import sys
import types
import collections.abc
from io import BytesIO, StringIO


def add_metaclass(metaclass):
    def wrapper(cls):
        orig_vars = cls.__dict__.copy()
        slots = orig_vars.get('__slots__')
        if slots is not None:
            if isinstance(slots, str):
                slots = [slots]
            for slots_var in slots:
                orig_vars.pop(slots_var)
        orig_vars.pop('__dict__', None)
        orig_vars.pop('__weakref__', None)
        if hasattr(cls, '__qualname__'):
            orig_vars['__qualname__'] = cls.__qualname__
        return metaclass(cls.__name__, cls.__bases__, orig_vars)
    return wrapper

def with_metaclass(meta, *bases):
    class metaclass(type):
        def __new__(cls, name, this_bases, d):
            return meta(name, bases, d)
    return type.__new__(metaclass, 'temporary_class', (), {})

collections_abc_module = types.ModuleType('collections_abc')
for attr in dir(collections.abc):
    setattr(collections_abc_module, attr, getattr(collections.abc, attr))

moves_module = types.ModuleType('moves')
moves_module.collections_abc = collections.abc
setattr(moves_module, 'collections_abc', collections_abc_module)

six_module = types.ModuleType('six')
six_module.PY2 = False
six_module.PY3 = True
six_module.moves = moves_module
six_module.string_types = (str,)
six_module.integer_types = (int,)
six_module.text_type = str
six_module.binary_type = bytes
six_module.add_metaclass = add_metaclass
six_module.with_metaclass = with_metaclass
six_module.BytesIO = BytesIO
six_module.StringIO = StringIO
six_module.u = lambda s: s
six_module.b = lambda s: s.encode('utf-8')

sys.modules['six'] = six_module
sys.modules['six.moves'] = moves_module
sys.modules['six.moves.collections_abc'] = collections_abc_module
sys.modules['spyne.util.six'] = six_module
sys.modules['spyne.util.six.moves'] = moves_module
sys.modules['spyne.util.six.moves.collections_abc'] = collections_abc_module

from wsgiref.simple_server import make_server
from soap.server.soap_app import wsgi_application

if __name__ == '__main__':
    print("="*60)
    print(" SERVIDOR SOAP - Módulo Alumno (UV)")
    print("="*60)
    print(" URL:  http://127.0.0.1:8000")
    print(" WSDL: http://127.0.0.1:8000/?wsdl")
    print("="*60)
    server = make_server('127.0.0.1', 8000, wsgi_application)
    print(" ✓ Servidor activo. Presiona Ctrl+C para detener.")
    print("="*60)
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\n Servidor detenido.")