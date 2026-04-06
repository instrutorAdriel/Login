package com.example.demo;

import atlantafx.base.controls.Notification;
import atlantafx.base.theme.Styles;
import atlantafx.base.util.Animations;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Controller da tela principal de agendamento (agenda-view.fxml).
 *
 * Responsabilidades:
 *  - Inicializar o DatePicker, a tabela de horários e as listas laterais.
 *  - Reagir à seleção de um dia no calendário.
 *  - Exibir os agendamentos do dia na grade de horários.
 *  - Abrir o formulário de novo agendamento em um Dialog.
 *  - Salvar e cancelar agendamentos via AgendamentoDAO.
 */
public class AgendaController{


}
