# Capstone: Simulación de Ecosistema Autómata Celular

Este proyecto es una simulación interactiva de un ecosistema en consola, implementado en Java. Utiliza el concepto de **autómata celular** para simular la interacción, movimiento, supervivencia y reproducción de diferentes elementos en un mapa, **en la ultima generacion llega un meteorito y el mapa queda vacio**.

El proyecto está preparado para ejecutarse tanto de forma local como en contenedores **Docker**, facilitando su despliegue.
**Y si eres de JalaU no copies porque mi codigo tiene algunos errores y modificaciones que solo yo pude explicar al defender mi capstone :b** fuera de eso me diverti mucho haciendo el capstone de progra 1, dale tu puedes **intentalo** :D.


## Elementos del Ecosistema

El mapa se compone de cuatro elementos principales:

*   **Vacío (⬜ / `0`)**: Representa celdas vacías del terreno donde pueden nacer nuevos elementos.
*   **Árbol (🌳 / `1`)**: Elemento estático que requiere agua cercana para sobrevivir y puede propagarse a celdas vacías.
*   **Animal (🐒 / `2`)**: Elemento móvil que se desplaza en una dirección específica. Requiere árboles (alimento) y agua para sobrevivir, y puede reproducirse.
*   **Agua (🌊 / `3`)**: Elemento que se expande hacia abajo, nutriendo a árboles y animales.



## Parámetros de Configuración

La simulación se ejecuta pasando argumentos por línea de comandos utilizando el formato `clave=valor`. Todos los siguientes parámetros son obligatorios:

| Parámetro | Descripción | Valores Permitidos |
| :--- | :--- | :--- |
| **`w`** | Ancho de la cuadrícula (columnas) | `5`, `10`, `15`, `20`, `40`, `80` |
| **`h`** | Alto de la cuadrícula (filas) | `5`, `10`, `15`, `20`, `40` |
| **`g`** | Número de generaciones a simular | Entero de `0` a `1000` (`0` para ejecución infinita) |
| **`s`** | Velocidad / Tiempo de espera entre generaciones (ms) | `0`, `250`, `500`, `1000`, `5000` |
| **`n`** | Dirección del movimiento inicial de los animales | `1` (Derecha), `2` (Abajo), `3` (Izquierda), `4` (Arriba) |
| **`m`** | Configuración del mapa inicial | `rnd` (aleatorio) o una representación en cadena (ver abajo) |

### Formato de Mapa Personalizado (`m`)
Puedes definir un mapa inicial específico pasando una cadena de texto a `m`.
- Usa los números `0`, `1`, `2`, `3` para colocar elementos en el mapa.
- Usa `#` para separar las filas.
- **Ejemplo**: `m=01030#201#0003##` define un mapa fila por fila. Si faltan celdas para cubrir la dimensión (`w` x `h`), se completarán automáticamente con celdas vacías (`0`).

---

## Cómo Ejecutar Localmente

### Prerrequisitos
*   **Java JDK 17** o superior instalado en tu sistema.

### Pasos

1.  **Clonar el repositorio**:
    

2.  **Compilar el proyecto**:

3.  **Ejecutar la simulación**:
    Ejecuta el archivo principal pasándole los parámetros deseados. Por ejemplo, una simulación de 10x10 con 20 generaciones y mapa aleatorio:
    ```bash
    java -cp bin Capstone w=10 h=10 g=20 s=500 n=2 m=rnd
    ```

    O un mapa personalizado de 5x5:
    ```bash
    java -cp bin Capstone w=5 h=5 g=15 s=1000 n=1 m=00010#00320#00110#00220#00000
    ```

---

## 🐳 Cómo Ejecutar con Docker (Imágenes)

Puedes empaquetar y ejecutar este proyecto dentro de un contenedor Docker de manera muy sencilla utilizando la imagen Docker proporcionada en el `Dockerfile`.

### Prerrequisitos
*   **Docker** instalado y ejecutándose.

### Pasos para Construir y Correr la Imagen

1.  **Construir la imagen de Docker**:
    Desde la raíz del proyecto (donde se encuentra el `Dockerfile`), ejecuta el siguiente comando para compilar y empaquetar la aplicación:
    ```bash
    docker build -t capstone-ecosystem .
    ```

2.  **Ejecutar el contenedor de Docker**:
    Corre la simulación directamente a través del contenedor interactivo (`-it`), pasando los argumentos de configuración al final del comando:
    ```bash
    docker run -it capstone-ecosystem w=10 h=10 g=20 s=500 n=2 m=rnd
    ```

    *Nota: El parámetro `-it` es fundamental para poder ver la animación en la terminal en tiempo real.*



## 📜 Reglas de la Simulación

En cada generación, el ecosistema evoluciona siguiendo estas reglas automáticas:

1.  **Nacimiento de Árboles**: Un espacio vacío (`0`) se convierte en Árbol (`1`) si tiene al menos 2 árboles en su vecindario inmediato (de radio 1).
2.  **Supervivencia de Árboles**: Un árbol sobrevive a la siguiente generación solo si hay agua en su vecindario externo (radio 2). Si no, se seca y se convierte en vacío.
3.  **Crecimiento del Agua**: El agua se expande hacia abajo a los espacios vacíos adyacentes (en generaciones múltiplos de 3).
4.  **Movimiento de Animales**: Los animales se desplazan un espacio en la dirección `n` especificada (en generaciones pares). Si chocan contra los límites del mapa u otros elementos que no sean vacíos o árboles, permanecen en su posición.
5.  **Supervivencia de Animales**: Un animal sobrevive si en su vecindario externo (radio 2) hay tanto agua como árboles (alimento). De lo contrario, muere.
6.  **Nacimiento de Animales**: Un animal nace en un espacio vacío si hay exactamente 2 animales en su vecindario inmediato y cuenta con agua y árboles en su vecindario externo (en generaciones impares).