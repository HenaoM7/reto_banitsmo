# language: es
@BanistmoProveedores
Característica: Navegación y descarga de documento de políticas de proveedores en Banistmo

  @DescargaDocumentosProveedores
  Escenario: Navegar hasta el documento de políticas de proveedores y validar pantalla emergente
    Dado que el usuario navega en el sitio de Banistmo personas
    Cuando selecciona la opcion Acerca de Nosotros del menu principal
    Y selecciona la opcion Informacion Corporativa del submenu desplegado
    Y selecciona la opcion Proveedores del menu de Informacion Corporativa
    Y el descarga el documento de politica de tratamiento de proveedores
    Entonces se debe visualizar la pantalla emergente con el titulo "Aviso de Convocatoria"