# Historias de Usuario

- **HU-01 (Autenticación):** Como usuario, quiero iniciar sesión con mi correo y contraseña para acceder al sistema.
  - *Criterios:* Si las credenciales son válidas, debo ingresar al `MenuActivity`; en caso contrario, ver mensaje de error.

- **HU-02 (Ubicación):** Como usuario autenticado, quiero guardar mi ubicación para que el administrador pueda gestionar el despacho.
  - *Criterios:* Al tocar **Guardar ubicación**, se escribe lat/lon/timestamp bajo `/ubicaciones/{uid}/` en Realtime DB.

- **HU-03 (Compatibilidad):** Como administrador, quiero que la app funcione desde Android Lollipop hasta Oreo para cubrir mi parque de dispositivos.
  - *Criterios:* La app compila con `minSdk 21` y corre en AVD físico y virtual.
