# 3D Game Engine

## Description of the Project

This Java project builds a small 3D rendering engine with LWJGL. It opens a resizable GLFW window, runs a fixed-step game loop, uploads indexed mesh data, applies perspective and world transformations, and renders a textured, rotating cube.

## User Stories

- As a user, I can open and resize a window that displays a 3D scene.
- As a learner, I can inspect the cube mesh, texture coordinates, and shader resources.
- As a user, I can move and rotate the cube while the engine runs.
- As a developer, I can attach a mesh to a game item with its own position, rotation, and scale.

## Setup

### Prerequisites

- Java 11 or later
- Apache Maven
- A system with an OpenGL 3.3 compatible graphics driver

Run the saved checks from the project root:

    ./scripts/test.sh

Start the interactive demo with:

    mvn exec:java

The arrow keys move the cube on the X and Y axes. The cube rotates around all three axes, and the up and down keys also adjust the background color.

## Technologies Used

- Java 11
- LWJGL 3 for GLFW and OpenGL
- JOML for vector and matrix operations
- GLSL 3.30 vertex and fragment shaders
- Java ImageIO for PNG decoding
- Maven and javac

## Demo

The demo renders a perspective textured cube from an indexed mesh. Each cube face has its own set of texture coordinates. The included 16 by 16 checkerboard texture is loaded from the classpath, uploaded to OpenGL, and mipmapped.

## Future Work

- Add a view matrix and camera controls.
- Load mesh data from model files.
- Add lighting and material properties.

## Resources

- [3D Game Development with LWJGL 3](https://lwjglgamedev.gitbooks.io/3d-game-development-with-lwjgl/content/)
- [LWJGL](https://www.lwjgl.org/)
- [JOML](https://github.com/JOML-CI/JOML)
