package my_app.javainsider.client;

import javafx.scene.control.Alert;
import my_app.javainsider.client.ClientUtils;
import my_app.javainsider.client.clientdefault.ClientDefault;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ClientImpl extends ClientDefault {

    private Locale localeBr = Locale.forLanguageTag("pt-BR"); //TODO test-1-2

    static List<ClientImpl> clientsList = new ArrayList<>();

    public static List<ClientImpl> getClientsList() {
        return List.copyOf(clientsList);
    }

    protected ClientImpl(long clientId, String clientFirstName, String clientMidleName, String clientLastName, String clientID, String clientCpf, String streetAdress, String cepStreet, long numberHouse, String neighborhood, String city, String state, String clientCellPhone, LocalDate createdAt) {
        super(clientId, clientFirstName, clientMidleName, clientLastName, clientID, clientCpf, streetAdress, cepStreet, numberHouse, neighborhood, city, state, clientCellPhone, createdAt);
    }

    protected ClientImpl(){}

    private void showAlert(Alert.AlertType type, String title, String message) {

        Runnable show = () -> {
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        };

        if (javafx.application.Platform.isFxApplicationThread()) {
            show.run();
        } else {
            javafx.application.Platform.runLater(show);
        }
    }

    @Override
    protected void createClient(String clientFirstName, String clientMidleName, String clientLastName, String clientID, String clientCpf, String streetAdress, String cepStreet, long numberHouse, String neigbborhood, String city, String state, String clientCellPhone) {

        if (ClientUtils.checkingAll(clientID, clientCpf, cepStreet, clientCellPhone)) {
            if (checkingSameClientFullName(clientFirstName, clientMidleName, clientLastName) == false) {
                if (checkingSameID(clientID) == false) {
                    if (checkingSameCpf(clientCpf) == false) {

                        ClientImpl client = new ClientImpl(staticClientId++, clientFirstName, clientMidleName, clientLastName, clientID, clientCpf, streetAdress, cepStreet, numberHouse, neigbborhood, city, state, clientCellPhone, LocalDate.now());
                        clientsList.add(client);
//                        IO.println("-----------------------------------------------------------------------------------------------------------------------------");
//                        IO.println(String.format(localeBr, "Cliente: %s %s %s -> Cadastrado com sucesso!", clientFirstName, clientMidleName, clientLastName));
//                        IO.println("-----------------------------------------------------------------------------------------------------------------------------");
                        showAlert(
                                Alert.AlertType.CONFIRMATION,
                                "Cadastro de Cliente",
                                String.format(localeBr, "Cliente: %s %s %s -> Cadastrado com sucesso!", clientFirstName, clientMidleName, clientLastName)
                        );

                    } else {
//                        IO.println("----------------------------------------------------------------------------------------------------");
//                        IO.println("Verifique se o número de identidade está corretos e cadastre novamente.");
//                        IO.println("----------------------------------------------------------------------------------------------------");
                        showAlert(
                                Alert.AlertType.WARNING,
                                "Cadastro de cliente",
                                "Verifique se o número de identidade está corretos e cadastre novamente."

                        );
                    }
                } else {
//                    IO.println("----------------------------------------------------------------------------------------------------");
//                    IO.println("Verifique se o número de identidade está corretos e cadastre novamente.");
//                    IO.println("----------------------------------------------------------------------------------------------------");
                    showAlert(
                            Alert.AlertType.WARNING,
                            "Cadastro de cliente",
                            "Verifique se o número do CPF está corretos e cadastre novamente."

                    );
                }

            } else {
//                IO.println("----------------------------------------------------------------------------------------------------");
//                IO.println("Verifique o nome completo correto e cadastre novamente.");
//                IO.println("----------------------------------------------------------------------------------------------------");

                showAlert(
                        Alert.AlertType.WARNING,
                        "Cadastro de cliente",
                        "Verifique o nome completo correto e cadastre novamente."
                );
            }

        } else {
//            IO.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
//            IO.println(String.format(localeBr, "Formato de dados incorretos, impossível cadastrar o cliente -> %s %s %s", clientFirstName, clientMidleName, clientLastName));
//            IO.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
            showAlert(
                    Alert.AlertType.WARNING,
                    "Cadastro de cliente",
                    String.format(localeBr, "Formato de dados incorretos, impossível cadastrar o cliente -> %s %s %s", clientFirstName, clientMidleName, clientLastName)
            );
        }
    }

    private boolean checkingSameClientFullName(String clientFirstName, String clientMidleName, String clientLastName) {
        boolean isSameClient = clientsList
                .stream()
                .anyMatch(c -> c.getClientFirstName().equalsIgnoreCase(clientFirstName) && c.getClientMidleName().equalsIgnoreCase(clientMidleName) && c.getClientLastName().equalsIgnoreCase(clientLastName));
        if (isSameClient) {
            IO.println("----------------------------------------------------------------------------------------------------");
            IO.println(String.format(localeBr, "Cliente %s %s %s -> Já cadastrado anteriormente. Impossível cadastrar.", clientFirstName, clientMidleName, clientLastName));
            IO.println("----------------------------------------------------------------------------------------------------");

            showAlert(
                    Alert.AlertType.WARNING,
                    "Cadastro de cliente",
                    String.format(localeBr, "Cliente %s %s %s -> Já cadastrado anteriormente. Impossível cadastrar.", clientFirstName, clientMidleName, clientLastName)
            );

        } else {
            IO.println("----------------------------------------------------------------------------------------------------");
            IO.println(String.format(localeBr, "Cliente: %s %s %s -> Cadastrado com sucesso!", clientFirstName, clientMidleName, clientLastName));
            IO.println("----------------------------------------------------------------------------------------------------");

            showAlert(
                    Alert.AlertType.CONFIRMATION,
                    "Cadastro de cliente",
                    String.format(localeBr, "Cliente: %s %s %s -> Cadastrado: Sucesso!", clientFirstName, clientMidleName, clientLastName)
            );
        }

        return isSameClient;
    }

    private boolean checkingSameID(String clientID) {
       boolean isSameClientID = clientsList
                .stream()
                .anyMatch(c -> c.getClientID().equals(clientID));
       if (isSameClientID) {
           IO.println("----------------------------------------------------------------------------------------------------");
           IO.println(String.format(localeBr, "Identidade Nº %s -> Já cadastrado anteriormente. Impossível cadastrar.", clientID));
           IO.println("----------------------------------------------------------------------------------------------------");
       } else {
           IO.println("----------------------------------------------------------------------------------------------------");
           IO.println(String.format(localeBr, "Identidade Nº %s -> cadastrado com sucesso.", clientID));
           IO.println("----------------------------------------------------------------------------------------------------");
       }
       return isSameClientID;
    }

    private boolean checkingSameCpf(String clientCpf) {
        boolean isSameClientCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));
        if (isSameClientCpf) {
            IO.println("----------------------------------------------------------------------------------------------------");
            IO.println(String.format(localeBr, "CPF Nº %s -> Já cadastrado anteriormente. Impossível cadastrar.", clientCpf));
            IO.println("----------------------------------------------------------------------------------------------------");
        } else {
            IO.println("----------------------------------------------------------------------------------------------------");
            IO.println(String.format(localeBr, "CPF Nº %s -> cadastrado com sucesso.", clientCpf));
            IO.println("----------------------------------------------------------------------------------------------------");
        }
        return isSameClientCpf;
    }

    @Override
    protected ClientImpl findClientByCpf(String clientCpf) {
       boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

       if (isSimilarCpf) {
           clientsList
                   .stream()
                   .filter(c -> c.getClientCpf().equals(clientCpf))
                   .forEach(c -> {
                       IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                       IO.println("Cliente encontrado:");
                       IO.println();
                       IO.println(c);
                       IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                   });
       } else {
           IO.println("-------------------------------------------------------------------------------");
           IO.println(String.format(localeBr, "CPF Nº %s -> Inválido ou não cadastrado.", clientCpf));
           IO.println("-------------------------------------------------------------------------------");
       }


   return clientsList
               .stream()
               .filter(c -> c.getClientCpf().equals(clientCpf))
               .findFirst()
               .orElse(new ClientImpl(0, "","", "", "", "", "", "", 0, "", "", "", "", LocalDate.of(0001, 01, 01)));


    }

    @Override
    protected ClientImpl findClientByID(String clientID) {
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientID().equals(clientID));

        if (isSimilarCpf) {
            clientsList
                    .stream()
                    .filter(c -> c.getClientID().equals(clientID))
                    .forEach(c -> {
                        IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                        IO.println("Cliente encontrado:");
                        IO.println();
                        IO.println(c);
                        IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                    });
        } else {
            IO.println("-------------------------------------------------------------------------------");
            IO.println(String.format(localeBr, "Identidade Nº %s -> Inválido ou não cadastrado.", clientID));
            IO.println("-------------------------------------------------------------------------------");
        }


        return clientsList
                .stream()
                .filter(c -> c.getClientID().equals(clientID))
                .findFirst()
                .orElse(new ClientImpl(0, "","", "", "", "", "", "", 0, "", "", "", "", LocalDate.of(0001, 01, 01)));


    }

    @Override
    protected void setClientCpf(String clientID, String newClientCpf) {
        boolean isCpfFormat = ClientUtils.checkingCPF(newClientCpf);
        boolean isClientID = clientsList
                .stream()
                .anyMatch(c -> c.getClientID().equals(clientID));
        if (isCpfFormat) {
            if (isClientID) {
                clientsList
                    .stream()
                    .filter(c -> c.getClientID().equals(clientID))
                    .forEach(c -> {
                        c.setClientCpf(newClientCpf);
                        IO.println(String.format(localeBr, "Cliente Nome: %s %s %s, CPF alterado para: %s -> com sucesso!", c.getClientFirstName(), c.getClientMidleName(), c.getClientLastName(), c.getClientCpf()));
                    });
            } else {
               IO.println(String.format(localeBr, "Formato de identidade inválido.\nou\nIdentidade inexistente.", clientID));
            }
        } else {
            IO.println(String.format(localeBr, "Formato de CPF %s -> Inválido!", newClientCpf));
        }
    }

    @Override
    protected void setClientID(String clientCpf, String newClientID) {
       boolean isFormatClientID = ClientUtils.checkingID(newClientID);

        boolean isSimilarClientCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));
        if (isFormatClientID) {
            if (isSimilarClientCpf) {
                clientsList
                        .stream()
                        .filter(c -> c.getClientCpf().equals(clientCpf))
                        .forEach(c -> {
                            c.setClientID(newClientID);
                            IO.println(String.format(localeBr, "Cliente Nome: %s %s %s, Identidade alterado para: %s -> com sucesso!", c.getClientFirstName(), c.getClientMidleName(), c.getClientLastName(), c.getClientID()));
                        });
            } else {
                IO.println(String.format(localeBr, "CPF %s, inválido ou inexistente -> Impossível alterar a identidade para: %s",clientCpf ,newClientID));
            }

        } else {
            IO.println(String.format(localeBr, "Formato de identidade %s -> inválido.", newClientID));
        }

    }

    @Override
    protected void setClientFirstname(String clientCpf, String newClientFirstName) {
       boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
       boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

       if (isFormatCpf) {
           if (isSimilarCpf) {
               clientsList
                       .stream()
                       .filter(c -> c.getClientCpf().equals(clientCpf))
                       .forEach(c -> {
                           c.setClientFirstName(newClientFirstName);
                           IO.println(String.format(localeBr, "Cliente CPF Nº %s -> Nome alterado para: %s, com sucesso!", c.getClientCpf(), c.getClientFirstName()));
                       });
           } else {
               IO.println(String.format(localeBr, "CPF Nº %s -> Não encontrado", clientCpf));
           }
       } else {
           IO.println(String.format(localeBr, "Impossível alterar o nome do cliente para: %s com o CPF %s informado!", newClientFirstName, clientCpf));
       }
    }

    @Override
    protected void setClientMidleName(String clientCpf, String newClientMidleName) {
        boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

        if (isFormatCpf) {
            if (isSimilarCpf) {
                clientsList
                        .stream()
                        .filter(c -> c.getClientCpf().equals(clientCpf))
                        .forEach(c -> {
                            c.setClientMidleName(newClientMidleName);
                            IO.println(String.format(localeBr, "Cliente CPF Nº %s -> Nome do meio alterado para: %s, com sucesso!", c.getClientCpf(), c.getClientMidleName()));
                        });
            } else {
                IO.println(String.format(localeBr, "CPF Nº %s -> Não encontrado", clientCpf));
            }
        } else {
            IO.println(String.format(localeBr, "Impossível alterar o nome do cliente para: %s com o CPF %s informado!", newClientMidleName, clientCpf));
        }
    }

    @Override
    protected void setClientLastName(String clientCpf, String newClientLastName) {
        boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

        if (isFormatCpf) {
            if (isSimilarCpf) {
                clientsList
                        .stream()
                        .filter(c -> c.getClientCpf().equals(clientCpf))
                        .forEach(c -> {
                            c.setClientLastName(newClientLastName);
                            IO.println(String.format(localeBr, "Cliente CPF Nº %s -> último nome alterado para: %s, com sucesso!", c.getClientCpf(), c.getClientLastName()));
                        });
            } else {
                IO.println(String.format(localeBr, "CPF Nº %s -> Não encontrado", clientCpf));
            }
        } else {
            IO.println(String.format(localeBr, "Impossível alterar o último nome do cliente para: %s com o CPF %s informado!", newClientLastName, clientCpf));
        }
    }

    @Override
    protected void setClientAdress(String clientCpf, String newStreetAdress) {
       boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
       boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

       if (isFormatCpf) {
           if (isSimilarCpf) {
               clientsList
                       .stream()
                       .filter(c -> c.getClientCpf().equals(clientCpf))
                       .forEach(c -> {
                           c.setStreetAdress(newStreetAdress);
                           IO.println(String.format(localeBr, "Nome da rua alterado para: %s -> Sucesso!", c.getStreetAdress()));
                       });
           } else {
               IO.println(String.format(localeBr, "Cliente com o CPF Nº %s, não encontrado. Impossível alterar o nome da rua para: %s", clientCpf, newStreetAdress));
           }
       } else {
           IO.println(String.format(localeBr, "Impossível com o número de CPF informado: %s", clientCpf));
       }
    }

    @Override
    protected void setClientCellPhone(String clientCpf, String newCellPhone) {
       boolean isclientCpfFormat = ClientUtils.checkingCPF(clientCpf);
       boolean isClientFormatCellPhone = ClientUtils.checkingClientCellPhone(newCellPhone);
       boolean isSimilarCpf = clientsList
               .stream()
               .anyMatch(c -> c.getClientCpf().equals(clientCpf));
       if (isclientCpfFormat) {
           if (isSimilarCpf) {
               if (isClientFormatCellPhone) {
                   clientsList
                           .stream()
                           .filter(c -> c.getClientCpf().equals(clientCpf))
                           .forEach(c -> {
                               IO.println(String.format(localeBr, "Cliente com o CPF Nº %s -> Número de telefone alterado para: %s. Sucesso!", c.getClientCpf(),  c.setClientCellPhone(newCellPhone)));
                           });
               } else {
                   IO.println(String.format(localeBr, "Impossível alterar o Nº do telefone com o formato informado -> %s", newCellPhone));
               }
           } else {
               IO.println(String.format(localeBr, "Cliente com o CPF Nº %s, não encontrado -> Impossível alterar o nº do telefone para: %s!", clientCpf, newCellPhone));
           }
       } else {
           IO.println(String.format(localeBr, "Impossível alterar o telefone Nº %s, como o CPF Nº %s informado.", newCellPhone, clientCpf));
       }
    }

    //TODO -> Já foi implementado a cima -> Redundância.
    @Override
    protected void setStreetAdress(String clientCpf, String newStreetCpf) {
        //TODO -> Já foi implementado a cima -> Redundância.
    }

    @Override
    protected void setCepStreet(String clientCpf, String newCepStreet) {
        boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
        boolean isFormatCep = ClientUtils.checkingCep(newCepStreet);
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

        if (isFormatCpf) {
            if (isFormatCep) {
                if (isSimilarCpf) {
                    clientsList
                            .stream()
                            .filter(c -> c.getClientCpf().equals(clientCpf))
                            .forEach(c -> {
                                IO.println(String.format(localeBr, "Cliente com o CPF: %s, CEP alterado para: %s. Sucesso!", c.getClientCpf(), c.setCepStreet(newCepStreet)));
                            });
                } else {
                    IO.println(String.format(localeBr, "Impossível realizar alterações com o nº do CPF %s, informado.", clientCpf));
                }
            } else {
                IO.println(String.format(localeBr, "Impossível alterar o nº do CEP com o CEP Nº %s informado.", newCepStreet));
            }
        } else {
            IO.println(String.format(localeBr, "Impossível alterar o número do CEP para: %s com o Nº de CPF: %s informado.", newCepStreet, clientCpf));
        }
    }

    @Override
    protected void setNumberHouse(String clientCpf, long newNumberHouse) {
       boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
       boolean isSimilarCpf = clientsList
               .stream()
               .anyMatch(c -> c.getClientCpf().equals(clientCpf));

       if (isFormatCpf) {
           if (isSimilarCpf) {
               clientsList
                       .stream()
                       .filter(c -> c.getClientCpf().equals(clientCpf))
                       .forEach(c -> {
                           System.out.println(String.format(localeBr, "Número da casa alterado para -> Nª %d. Sucesso!", c.setNumberHouse(newNumberHouse)));
                       });
           } else {
               IO.println(String.format(localeBr, "CPF %s encontrado", clientCpf));
           }
       } else {
           IO.println(String.format(localeBr, "Impossível alterar o número da casa para: %s, com o formato de CPF %s digitado", newNumberHouse, clientCpf));
       }
    }

    @Override
    protected void setNeighborhood(String clientCpf, String newNeighborhood) {
        boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));

        if (isFormatCpf) {
            if (isSimilarCpf) {
                clientsList
                        .stream()
                        .filter(c -> c.getClientCpf().equals(clientCpf))
                        .forEach(c -> {
                            IO.println(String.format(localeBr, "Nome do bairro do cliente alterado para: %s", c.setNeighborhood(newNeighborhood)));
                        });
            } else {
                IO.println(String.format(localeBr, "CPF Nº %s -> Não encontrado.", clientCpf));
            }
        } else {
            IO.println(String.format(localeBr, "Impossível alterar o nome do bairro para: %s com o formato de CPF %s informado", newNeighborhood, clientCpf));
        }
    }

    @Override
    protected void setCity(String clientCpf, String newCity) {
      boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
    boolean isSimilarCpf = clientsList
              .stream()
              .anyMatch(c -> c.getClientCpf().equals(clientCpf));
      if (isFormatCpf) {
          if (isSimilarCpf) {
              clientsList
                      .stream()
                      .filter(c -> c.getClientCpf().equals(clientCpf))
                      .forEach(c -> {
                          IO.println(String.format(localeBr, "Cidade alterada para: %s. Sucesso!", c.setCity(newCity)));
                      });
          } else {
              IO.println(String.format(localeBr, "Cliente CPF Nª, não encontrado -> Impossível alterar a cidade para: %s", clientCpf, newCity));
          }
      } else {
          IO.println(String.format(localeBr, "Impossível alterar a cidade para: %s, com o formato de CPF: %s, informado.", newCity, clientCpf));
      }
    }

    @Override
    protected void setState(String clientCpf, String newState) {
        boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));
        if (isFormatCpf) {
            if (isSimilarCpf) {
                clientsList
                        .stream()
                        .filter(c -> c.getClientCpf().equals(clientCpf))
                        .forEach(c -> {
                            IO.println(String.format(localeBr, "Cidade alterada para: %s. Sucesso!", c.setState(newState)));
                        });
            } else {
                IO.println(String.format(localeBr, "Cliente CPF Nª, não encontrado -> Impossível alterar o estado para: %s", clientCpf, newState));
            }
        }  else {
            IO.println(String.format(localeBr, "Impossível alterar o estado para: %s, com o formato de CPF: %s, informado.", newState, clientCpf));
        }
    }

    @Override
    protected void deleteClient(String clientCpf) {
        boolean isFormatCpf = ClientUtils.checkingCPF(clientCpf);
        boolean isSimilarCpf = clientsList
                .stream()
                .anyMatch(c -> c.getClientCpf().equals(clientCpf));
        if (isFormatCpf) {
            if (isSimilarCpf) {
                clientsList
                        .stream()
                        .filter(c -> c.getClientCpf().equals(clientCpf))
                        .forEach(c -> {
                            IO.println(String.format(localeBr, "Cliente: %s %s %s, com o CPF Nº %s -> deletado com sucesso!", c.getClientFirstName(), c.getClientMidleName(), c.getClientLastName(), c.getClientCpf()));
                        });
              clientsList
                        .removeIf(c -> c.getClientCpf().equals(clientCpf));
            } else {
                IO.println(String.format(localeBr, "Cliente com o CPF: %s, não encontrado -> Impossível deletar.", clientCpf));
            }
        } else {
            IO.println(String.format(localeBr, "Impossível deletar o cliente com o formato de CPF %s informado.", clientCpf));
        }
    }

    @Override
    protected void printClients() {
        if (!clientsList.isEmpty()) {
            IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            clientsList
                    .forEach(c -> {
                        IO.println(c);
                        IO.println();
                    });
            IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        } else {
            IO.println("Clientes não cadastrados, nada para mostrar.");
        }
    }
}
