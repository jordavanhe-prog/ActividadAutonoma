package com.Instituto.modelo.Presentacion;

import modelo.Dominio.Asignatura;
import modelo.Dominio.Asistencia;
import modelo.Dominio.Aula;
import modelo.Dominio.Calificacion;
import modelo.Dominio.Carrera;
import modelo.Dominio.Docente;
import modelo.Dominio.EntidadBase;
import modelo.Dominio.Estudiante;
import modelo.Dominio.Horario;
import modelo.Dominio.Matricula;
import modelo.Dominio.PeriodoAcademico;

import java.util.List;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        try {

            if (args.length != 2) {
                System.out.println(
                    "Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)"
                );
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            List<SistemaInstitucional> lista = new ArrayList<>();

            // Caso 1: Archivo TXT
            if (tipoArchivo.equalsIgnoreCase("TXT")) {

                System.out.println("Leyendo archivo TXT...");

                // Utilizamos el repositorio TXT correspondiente.

            // Caso 2: Archivo JSON
            } else if (tipoArchivo.equalsIgnoreCase("JSON")) {

                System.out.println("Leyendo archivo JSON...");

                // Aquí debes utilizar el repositorio JSON correspondiente.

            } else {

                System.out.println(
                    "Error: Tipo de archivo no válido. Utilice TXT o JSON."
                );
                return;
            }

            int contador = 1;

            for (SistemaInstitucional sistema : lista) {

                System.out.println(
                    contador + " - " +
                    sistema.getAsignatura() + ": " +
                    sistema.getAsistencia() + ": " +
                    sistema.getAula() + ": " +
                    sistema.getCalificacion() + ": " +
                    sistema.getCarrera() + ": " +
                    sistema.getDocente() + ": " +
                    sistema.getEntidadBase() + ": " +
                    sistema.getEntidades() + ": " +
                    sistema.getEstudiante() + ": " +
                    sistema.getHorario() + ": " +
                    sistema.getMatricula() + ": " +
                    sistema.getPeriodoAcademico()
                );

                contador++;
            }

        } catch (Exception e) {

            System.out.println(
                "Error al ejecutar la aplicación: " + e.getMessage()
            );

        }
    }
}