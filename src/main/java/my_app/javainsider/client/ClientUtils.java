package my_app.javainsider.client;

import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;

import java.util.Locale;

public final class ClientUtils {

    private static Locale localeBr = Locale.forLanguageTag("pt-BR");

    private static final ThreadLocal<StringBuilder> POPUP_BUFFER = new ThreadLocal<>();

    private ClientUtils(){}

    private static void printPopUp(String title, String message, Alert.AlertType type) {
        StringBuilder sb = POPUP_BUFFER.get();
        if (sb != null) {
            sb.append("-----------------------------------------------------------\n");
            sb.append(message).append("\n");
            sb.append("-----------------------------------------------------------\n");
        } else {
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        }
    }

    protected static boolean checkingID(String clientID) {
       boolean isIDFormat = clientID.matches("[0-9]{2}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{1}");

//       if (isIDFormat) {
//           IO.println("----------------------------------------------");
//           IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de identidade: %s -> válido.", clientID));
//           IO.println("----------------------------------------------");
//       } else {
//           IO.println("----------------------------------------------");
//           IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de indentidade: %s -> inválido.", clientID));
//           IO.println("----------------------------------------------");
//       }

        String msg = isIDFormat
                ? String.format(localeBr, "Formato de identidade: %s -> válido.", clientID)
                : String.format(localeBr, "Formato de indentidade: %s -> inválido.", clientID);

        printPopUp("Identidade", msg, isIDFormat ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING);

       return isIDFormat;
    }

    protected static boolean checkingCPF(String clientCpf) {

       boolean isFormatcpf = clientCpf.matches("[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}");
//        if (isFormatcpf) {
//            IO.println("----------------------------------------------");
//            IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de CPF: %s -> válido.", clientCpf));
//            IO.println("----------------------------------------------");
//        } else {
//            IO.println("----------------------------------------------");
//            IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de CPF: %s -> inválido.", clientCpf));
//            IO.println("----------------------------------------------");
//        }

        String msg = isFormatcpf
                ? String.format(localeBr, "Formato de CPF: %s -> válido.", clientCpf)
                : String.format(localeBr, "Formato de CPF: %s -> inválido.", clientCpf);

        printPopUp("CPF", msg, isFormatcpf ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING);
        return isFormatcpf;
    }

    protected static boolean checkingCep(String cepStreet) {
        boolean isformartCep = cepStreet.matches("[0-9]{2}\\.[0-9]{3}-[0-9]{3}");

//        if (isformartCep) {
//            IO.println("----------------------------------------------");
//            IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de CEP: %s -> válido.", cepStreet));
//            IO.println("----------------------------------------------");
//        } else {
//            IO.println("----------------------------------------------");
//            IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de CEP: %s -> inválido.", cepStreet));
//            IO.println("----------------------------------------------");
//        }

        String msg = isformartCep
                ? String.format(localeBr, "Formato de CEP: %s -> válido.", cepStreet)
                : String.format(localeBr, "Formato de CEP: %s -> inválido.", cepStreet);

        printPopUp("CEP", msg, isformartCep ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING);

        return isformartCep;
    }

    protected static boolean checkingClientCellPhone(String clientCellPhone) {
        boolean isFormarClientCellPhone = clientCellPhone.matches("\\([0-9]{2}\\)9[0-9]{4}-[0-9]{4}");

//        if (isFormarClientCellPhone) {
//            IO.println("----------------------------------------------");
//            IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de celular: %s -> válido.", clientCellPhone));
//            IO.println("----------------------------------------------");
//        } else {
//            IO.println("----------------------------------------------");
//            IO.println(String.format(Locale.forLanguageTag("pt-BR"), "Formato de celular: %s -> inválido.", clientCellPhone));
//            IO.println("----------------------------------------------");
//        }

        String msg = isFormarClientCellPhone
                ? String.format(localeBr, "Formato de celular: %s -> válido.", clientCellPhone)
                : String.format(localeBr, "Formato de celular: %s -> inválido.", clientCellPhone);

        printPopUp("Celular", msg, isFormarClientCellPhone ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING);

        return isFormarClientCellPhone;
    }

    protected static boolean checkingAll(String clientID, String clientCpf, String clientCep, String clientCellPhone) {
        POPUP_BUFFER.set(new StringBuilder());
        boolean localCheckingAll;

//        if (checkingID(clientID) && checkingCPF(checkingCpf) && checkingCep(clientCep) && checkingClientCellPhone(clientCellPhone)) {
//            localCheckingAll = true;
//
//        } else {
//            localCheckingAll = false;
//            IO.println("---------------------------------------------------------------");
//            IO.println("Verifique o formato dos documentos ou o formato do telefone.\n\n" +
//                    "FORMATOS ACEITOS:\n\n" +
//                    "Identidade formato: xx.xxx.xxx-x\n" +
//                    "CPF formato: xxx.xxx.xxx-xx\n" +
//                    "CEP formato:xx.xxx-xxx\n" +
//                    "Celular formato:(xx)9xxxx-xxxx");
//            IO.println("---------------------------------------------------------------");
//        }

        try {
            boolean idOk = checkingID(clientID);
            boolean cpfOk = checkingCPF(clientCpf);
            boolean cepOk = checkingCep(clientCep);
            boolean cellphoneOk = checkingClientCellPhone(clientCellPhone);

            if (idOk && cpfOk && cepOk && cellphoneOk) {
                localCheckingAll = true;
            } else {
                localCheckingAll = false;
                StringBuilder sb = POPUP_BUFFER.get();
                sb.append("---------------------------------------------------------------");
                sb.append("Verifique o formato dos documentos ou o formato do telefone.\n\n" +
                    "FORMATOS ACEITOS:\n\n" +
                    "Identidade formato: xx.xxx.xxx-x\n" +
                    "CPF formato: xxx.xxx.xxx-xx\n" +
                    "CEP formato:xx.xxx-xxx\n" +
                    "Celular formato:(xx)9xxxx-xxxx");
                sb.append("---------------------------------------------------------------");
            }

            Alert alert = new Alert(localCheckingAll ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR);
            alert.setTitle("Validação");
            alert.setHeaderText(null);
            alert.setContentText(POPUP_BUFFER.get().toString());
            alert.showAndWait();
        } finally {
            POPUP_BUFFER.remove();
        }

        return localCheckingAll;
    }

}
