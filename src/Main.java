import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalValidas = 0;

        int totalRed = 0, totalHardware = 0, totalSoftware = 0;
        int totalP1 = 0, totalP2 = 0, totalP3 = 0;
        int totalCorto = 0, totalMedio = 0, totalLargo = 0;

        int sumaMinutos = 0;
        boolean alertaCritica = false;

        while (true) {
            System.out.print("Folio (6 chars) o FIN: ");
            String folio = sc.next();

            if (folio.equalsIgnoreCase("FIN")) break;

            if (!ExtraU2Service.esFolioValido(folio)) {
                System.out.println("Folio inválido");
                continue;
            }

            System.out.print("Tipo (1=Red, 2=Hardware, 3=Software): ");

            // EJEMPLO COMPLETO de validación con hasNextInt + continue
            if (!sc.hasNextInt()) {
                System.out.println("Tipo inválido");
                return;
            }
            int tipo = sc.nextInt();

            if (!ExtraU2Service.esTipoValido(tipo)) {
                System.out.println("Tipo inválido");
                continue;
            }

            System.out.print("Severidad (1..5): ");
            if (!sc.hasNextInt()) {
                System.out.println("Severidad inválida");
                return;
            }
            int sev = sc.nextInt();

            if (!ExtraU2Service.esSeveridadValida(sev)) {
                System.out.println("Severidad inválida");
                continue;
            }

            System.out.print("Requiere visita (true/false): ");
            if (!sc.hasNextBoolean()) {
                System.out.println("Visita inválida");
                return;
            }
            boolean visita = sc.nextBoolean();

            System.out.print("Minutos estimados (5..240): ");
            if (!sc.hasNextInt()) {
                System.out.println("Minutos inválidos");
                return;
            }
            int min = sc.nextInt();

            if (!ExtraU2Service.esMinutoValido(min)) {
                System.out.println("Minutos inválidos");
                continue;
            }

            // Incidencia válida
            totalValidas++;
            sumaMinutos += min;

            // TODO A) Conteo por tipo:
            // - Si tipo == 1 incrementar totalRed
            if (tipo == 1){
                totalRed ++;
            }
            else if (tipo == 2){
                totalHardware ++;
            }
            else{
                totalSoftware ++;
            }
            // - Si tipo == 2 incrementar totalHardware

            // - En otro caso (tipo == 3) incrementar totalSoftware

            // Usa if/else if/else.

            String p = ExtraU2Service.prioridad(sev);

            // TODO B) Conteo por prioridad:
            if(p == "P1"){
                totalP1++;
            }else if(p == "P2"){
                totalP2++;
            }else{
                totalP3++;
            }
            // - Si p es "P1" incrementar totalP1
            // - Si p es "P2" incrementar totalP2
            // - En otro caso (P3) incrementar totalP3
            // Usa if/else if/else.

            String t = ExtraU2Service.clasificarTiempo(min);

            // TODO C) Conteo por tiempo:
            if(t == "CORTO"){
                totalCorto++;
            }else if(t == "MEDIO"){
                totalMedio++;
            }else{
                totalLargo++;
            }
            // - Si t es "CORTO" incrementar totalCorto
            // - Si t es "MEDIO" incrementar totalMedio
            // - En otro caso (LARGO) incrementar totalLargo
            // Usa if/else if/else.

            boolean v = ExtraU2Service.esAlertaCritica(tipo, sev, visita);

            if (v == true){
                System.out.print("ALERTA CRITICA");
                alertaCritica = true;
                break;
            }
            // TODO D) Alerta crítica:
            // - Usa el método ExtraU2Service.esAlertaCritica(tipo, sev, visita)
            // - Si regresa true:
            //   1) Imprime "ALERTA CRÍTICA"
            //   2) alertaCritica = true
            //   3) break

        }

        System.out.println("\n=== RESUMEN FINAL ===");
        System.out.println("Incidencias válidas: " + totalValidas);
        System.out.println("Red: " + totalRed);
        System.out.println("Hardware: " + totalHardware);
        System.out.println("Software: " + totalSoftware);
        System.out.println("P1: " + totalP1);
        System.out.println("P2: " + totalP2);
        System.out.println("P3: " + totalP3);
        System.out.println("CORTO: " + totalCorto);
        System.out.println("MEDIO: " + totalMedio);
        System.out.println("LARGO: " + totalLargo);

        double promedio = (totalValidas == 0) ? 0.0 : (sumaMinutos * 1.0 / totalValidas);
        System.out.printf("Promedio minutos: %.2f\n", promedio);

        System.out.println("Alerta crítica: " + (alertaCritica ? "SÍ" : "NO"));
    }
}
