public class ExtraU2Service {

    public static boolean esFolioValido(String folio) {
       return (folio.length() == 6);
    }

    public static boolean esTipoValido(int tipo) {
        // TODO: 1..3
        return (tipo > 1 && tipo < 3);

    }

    public static boolean esSeveridadValida(int sev) {
        // TODO: 1..5
        return (sev > 1 && sev< 5);
    }

    public static boolean esMinutoValido(int min) {
        // TODO: 5..240
        return (min > 5 && min < 240);
    }

    public static String prioridad(int sev) {
      if (sev == 5){
          return "p1";
      }
      else if (sev == 3 && sev == 4){
          return "p2";
      }
      else {
          return "p3";
      }
        // TODO:
        // P1 si sev == 5
        // P2 si sev == 3 o 4
        // P3 si sev == 1 o 2

    }

    public static String clasificarTiempo(int min) {
       if (min >= 30){
           return "corto";
       }
       else if (min == 31 && min == 120){
           return "medio";
       }
       else {
           return "largo";
       }
        // TODO:
        // CORTO <= 30
        // MEDIO 31..120
        // LARGO > 120
    }

    public static boolean esAlertaCritica(int tipo, int sev, boolean visita) {
        if( tipo = 1, sev == 5, visita == true) {
            System.out.println("alerta critica");
        }

        // TODO: tipo Red (1) y sev==5 y visita==true

    }
}
