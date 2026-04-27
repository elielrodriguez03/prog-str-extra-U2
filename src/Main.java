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
            if (!sc.hasNextInt()) {
                System.out.println("Tipo inválido");
                sc.next();
                continue;
            }
            int tipo = sc.nextInt();
            if (!ExtraU2Service.esTipoValido(tipo)) {
                System.out.println("Tipo inválido");
                continue;
            }

            System.out.print("Severidad (1..5): ");
            if (!sc.hasNextInt()) {
                System.out.println("Severidad inválida");
                sc.next();
                continue;
            }
            int sev = sc.nextInt();
            if (!ExtraU2Service.esSeveridadValida(sev)) {
                System.out.println("Severidad inválida");
                continue;
            }

            System.out.print("Requiere visita (true/false): ");
            if (!sc.hasNextBoolean()) {
                System.out.println("Visita inválida");
                sc.next();
                continue;
            }
            boolean visita = sc.nextBoolean();

            System.out.print("Minutos estimados (5..240): ");
            if (!sc.hasNextInt()) {
                System.out.println("Minutos inválidos");
                sc.next();
                continue;
            }
            int min = sc.nextInt();
            if (!ExtraU2Service.esMinutoValido(min)) {
                System.out.println("Minutos inválidos");
                continue;
            }

            totalValidas++;
            sumaMinutos += min;

            if (tipo == 1) {
                totalRed++;
            } else if (tipo == 2) {
                totalHardware++;
            } else if (tipo == 3) {
                totalSoftware++;
            }

            String p = ExtraU2Service.prioridad(sev);
            if (p.equalsIgnoreCase("p1")) {
                totalP1++;
            } else if (p.equalsIgnoreCase("p2")) {
                totalP2++;
            } else {
                totalP3++;
            }

            String t = ExtraU2Service.clasificarTiempo(min);
            if (t.equalsIgnoreCase("corto")) {
                totalCorto++;
            } else if (t.equalsIgnoreCase("medio")) {
                totalMedio++;
            } else {
                totalLargo++;
            }

            if (ExtraU2Service.esAlertaCritica(tipo, sev, visita)) {
                System.out.println("ALERTA CRÍTICA");
                alertaCritica = true;
                break;
            }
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

        sc.close();
    }
}