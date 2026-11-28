package com.dubem.engine;

import static org.lwjgl.opengl.GL20.*;

final class ShaderProgram {
    private final int programId;
    private int vertexShaderId;
    private int fragmentShaderId;

    ShaderProgram() throws Exception {
        programId = glCreateProgram();
        if (programId == 0) {
            throw new IllegalStateException("Could not create shader program");
        }
    }

    void createVertexShader(String source) throws Exception {
        vertexShaderId = createShader(source, GL_VERTEX_SHADER);
    }

    void createFragmentShader(String source) throws Exception {
        fragmentShaderId = createShader(source, GL_FRAGMENT_SHADER);
    }

    private int createShader(String source, int type) throws Exception {
        int shaderId = glCreateShader(type);
        if (shaderId == 0) {
            throw new IllegalStateException("Could not create shader of type " + type);
        }
        glShaderSource(shaderId, source);
        glCompileShader(shaderId);
        if (glGetShaderi(shaderId, GL_COMPILE_STATUS) == 0) {
            String log = glGetShaderInfoLog(shaderId, 1024);
            glDeleteShader(shaderId);
            throw new IllegalStateException("Could not compile shader: " + log);
        }
        glAttachShader(programId, shaderId);
        return shaderId;
    }

    void link() throws Exception {
        glLinkProgram(programId);
        if (glGetProgrami(programId, GL_LINK_STATUS) == 0) {
            throw new IllegalStateException("Could not link shader program: "
                    + glGetProgramInfoLog(programId, 1024));
        }
        detachAndDelete(vertexShaderId);
        detachAndDelete(fragmentShaderId);
        glValidateProgram(programId);
        if (glGetProgrami(programId, GL_VALIDATE_STATUS) == 0) {
            System.err.println("Shader validation warning: " + glGetProgramInfoLog(programId, 1024));
        }
    }

    void bind() {
        glUseProgram(programId);
    }

    void unbind() {
        glUseProgram(0);
    }

    void cleanup() {
        unbind();
        glDeleteProgram(programId);
    }

    private void detachAndDelete(int shaderId) {
        if (shaderId != 0) {
            glDetachShader(programId, shaderId);
            glDeleteShader(shaderId);
        }
    }
}
