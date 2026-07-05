# Taller 4: Sistema de Colección Pokémon TCG

Este repositorio contiene el código fuente del Taller 4, un proyecto desarrollado en Java con interfaz gráfica (GUI) para gestionar una colección de cartas de Pokémon TCG. 

## Autores
- Ángel Olivares
- Jason Tapia

## Descripción del Proyecto
El programa permite a los usuarios administrar sus cartas obtenidas en sobres, listarlas, ordenarlas y calcular sus puntuaciones de poder de forma automática. Toda la información se guarda y se lee desde el archivo `Sobres.txt` para asegurar que los cambios se mantengan guardados después de cerrar la aplicación.

## Funcionalidades Principales
- **Pestaña de Administración:** - Agregar nuevas cartas a la colección.
  - Modificar los atributos específicos de las cartas existentes.
  - Eliminar cartas (borra los datos, pero no la imagen del sistema).
- **Pestaña de Colección:** - Ver todas las cartas almacenadas.
  - Ordenar la lista utilizando tres filtros: por Nombre, por Rareza y por Poder.
  - Hacer clic en cualquier carta para abrir una vista ampliada que muestra su imagen, atributos y poder calculado.

## Patrones de Diseño Implementados
Para la arquitectura del software, se implementaron los siguientes patrones de diseño:
1. **Singleton:** Se aplicó en la clase `SistemaImpl` para garantizar que exista una única instancia del sistema manejando la lista de cartas en todo momento.
2. **Factory:** Se implementó en `CartaFactory` para centralizar y gestionar la creación de los distintos tipos de objetos (Pokemon, Item, Supporter, Energy) al leer los datos.
3. **Visitor:** Usado mediante `CalculadorPoderVisitor` para separar la lógica del cálculo de poder. Esto permite aplicar distintas fórmulas dependiendo de la clase específica de la carta sin tener que modificar la estructura de las cartas.
4. **Strategy:** Utilizado con la interfaz `EstrategiaOrden` para poder intercambiar dinámicamente el método de ordenamiento de la colección (por rareza, nombre o poder).

## Instrucciones y Consideraciones
- **Imágenes:** Las imágenes de las cartas deben estar guardadas con el formato `{nombreCarta}.png` (o su respectiva extensión) para que el programa las reconozca. Si una carta no tiene imagen asignada, el sistema cargará automáticamente una imagen por defecto (`default.png`) para evitar que la interfaz se rompa.
- **Archivo de guardado:** El archivo de texto `Sobres.txt` utiliza el formato `NombreCarta;Rareza;Tipo;...` y no debe alterarse su estructura manualmente para evitar errores de lectura.
- **Ejecución:** El punto de entrada del programa es la clase `Main.java`, la cual inicializa el sistema y lanza la `VentanaPrincipal`.

## Documentación Adicional
En la raíz de este repositorio se encuentran los siguientes archivos en PDF como parte de los entregables requeridos:
- `Modelo_de_Dominio.pdf`: Abstracción conceptual del problema.
- `Diagrama_de_Clases.pdf`: Arquitectura y relaciones técnicas del código implementado.
