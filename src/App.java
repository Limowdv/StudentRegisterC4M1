import java.util.Scanner;

public class App {
    static String name;
    static double[] grades = new double[3];
    public static void main(String[] args) throws Exception {

        Scanner s = new Scanner(System.in);
        int option;

        do {
        showMenu();
        System.out.print("Seleccione una opción: ");
        option = s.nextInt();
        s.nextLine(); 

        switch (option) {
            case 1:
                infoRegister(s);

                break;
            case 2:
                showStudentInfo();
                break;
            case 3:
                System.out.printf("Promedio: %.2f%n", studentGradeAsverage());
                break;
            case 4:
                clearStudentData();
                break;
            case 5:
                averageResult();
                break;
            case 0:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    } while (option != 0);

    s.close();
}

    //Menu principal con las funciones del sistema
    static void showMenu(){
            System.out.println("--- Sistema de registro de estudiantes");
            System.out.println("""
            1. Registrar datos de un estudiante
            2. Mostrar datos del estudiante actual
            3. Calcular promedio de notas del estudiante actual
            4. Limpiar los datos registrados
            5. Estado del estudiante
            0. Salir
            """);
    }

    static void infoRegister(Scanner s){

        //Verificacion de nombre sin vacios o espacios en blanco
        String namee;
        do {
            System.out.println("Ingrese el nombre del estudiante a registrar");
            namee = s.nextLine();
            if (!nameValidation(namee)) {
                System.out.println("El nombre del estudiante es obligatorio");
            }
        } while (!nameValidation(namee));

        //Validacion de sobreescritura solo si ya hay un estudiante regristrado
        if(name != null && !name.isBlank()){
            System.out.println("Ya hay un estudiante registrado, desea sobreescribir los datos? (Solo responder si o no)");
            String sobreescribir;
            do {
            sobreescribir = s.nextLine();
            if(sobreescribir.equalsIgnoreCase("no")){
                return;
            }
            } while (!sobreescribir.equalsIgnoreCase("si"));
        }

        //Bucle para guardar las notas del estudiante actual
        double[]respaldo = new double[3];
        for (int i = 0; i < grades.length; i++) {
        double grade;
            do {
                System.out.println("Ingrese la nota numero: " + (i+1));
                grade = s.nextDouble();
                s.nextLine();
                if(!gradeValidation(grade)){
                    System.out.println("La nota ingresada no tiene un valor valido");
                }
            } while (!gradeValidation(grade));
            respaldo[i] = grade;
            }

            //Resumen de los datos por guardar
            System.out.printf("Los datos a registrar del estudiante son: \nNombre: %s \nSus calificaciones son: ", namee);
            System.out.println(respaldo);

            //Confirmacion de datos
            String confirmar;
            do {
                System.out.println("Confirma los datos para el registro del estudiante? Solo Si o no");
                confirmar = s.nextLine();
                if(confirmar.equalsIgnoreCase("no")){
                    return;
                }
            } while (!confirmar.equalsIgnoreCase("si"));

            //Almacenamiento de los datos en las variables globales
            name = namee;
            grades = respaldo;
        }

    //Metodo que muestra en pantalla los datos del estudiante registrado
    static void showStudentInfo(){
        //Mensaje de estudiante no registrado
        if(name == null && name.isBlank()){
            System.out.println("No existe un estudiante registrado");
            return;
        }

        System.out.printf("""
            -- Datos del ultimo estudiante registrado --
            Nombre: %s
            Notas: 
            """, name);

            for (int i = 0; i < grades.length; i++) {
                System.out.println(grades[i]);
            }
    }

    //Funcion que calcula el promedio de las notas del estudiante ya registrado
    static double studentGradeAsverage(){
        double summation = 0;
        for (int i = 0; i < grades.length; i++) {
            summation+=grades[i];
        }
        double average = summation/(grades.length);
        return average;
    }

    //Verifica que el nombre no sea nulo o este vacio
    static boolean nameValidation(String name){
        return !name.isBlank() && name !=null;
    }

    //Verifica que las notas esten en un rango de 0.0 a 5.0
    static boolean gradeValidation(double grade){
        return grade>=0 && grade <=5;
    }

    //Limpia los datos del estudiante registrado 
    static void clearStudentData(){
        name = "";
        for (int i = 0; i < grades.length; i++) {
            grades[i] = 0;
        }
        System.out.println("La informacion de estudiante ha sido limpiada");
    }

    //Determina si un estudiante aprueba o no en base al promedio de notas
    static void averageResult(){
        if(name == null && name.isBlank()){
            System.out.println("No hay estudiantes registrados");
            return;
        }
        System.out.println("El estudiante ha " + (studentGradeAsverage()>=3.0 ? "Aprobado" : "Reprobado"));
    }
}
    

