public class TelaAfericao extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaAfericao.class.getName());

    
   public TelaAfericao() {

    initComponents();
    
    carregarTabela();

    configurarAcessibilidade();

    setFocusTraversalPolicy(
        new java.awt.FocusTraversalPolicy() {

            @Override
            public java.awt.Component getComponentAfter(
                    java.awt.Container focusCycleRoot,
                    java.awt.Component aComponent) {

                if (aComponent == TextData) return TextHora;
                if (aComponent == TextHora) return TextSistolica;
                if (aComponent == TextSistolica) return TextDiastolica;
                if (aComponent == TextDiastolica) return CheckEstresse;
                if (aComponent == CheckEstresse) return ButtonSalvar;

                return TextData;
            }

            @Override
            public java.awt.Component getComponentBefore(
                    java.awt.Container focusCycleRoot,
                    java.awt.Component aComponent) {

                if (aComponent == ButtonSalvar) return CheckEstresse;
                if (aComponent == CheckEstresse) return TextDiastolica;
                if (aComponent == TextDiastolica) return TextSistolica;
                if (aComponent == TextSistolica) return TextHora;
                if (aComponent == TextHora) return TextData;

                return ButtonSalvar;
            }

            @Override
            public java.awt.Component getFirstComponent(
                    java.awt.Container focusCycleRoot) {
                return TextData;
            }

            @Override
            public java.awt.Component getLastComponent(
                    java.awt.Container focusCycleRoot) {
                return ButtonSalvar;
            }

            @Override
            public java.awt.Component getDefaultComponent(
                    java.awt.Container focusCycleRoot) {
                return TextData;
            }
        }
    );
    configurarAtalhos();
    
  }
   
   
private void carregarTabela() {

    javax.swing.table.DefaultTableModel modelo =
            (javax.swing.table.DefaultTableModel) Table.getModel();

    // Limpa a tabela antes de carregar
    modelo.setRowCount(0);

    try {
        java.util.ArrayList<Medicao> medicoes =
                ArquivoExcel.carregar();

        for (Medicao medicao : medicoes) {

            modelo.addRow(new Object[] {
                medicao.getData(),
                medicao.getHora(),
                medicao.getSistolica(),
                medicao.getDiastolica(),
                medicao.isEstresse()
            });
        }

    } catch (java.io.IOException | NumberFormatException erro) {

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Não foi possível carregar o histórico do Excel!\n"
                + erro.getMessage(),
                "Erro ao carregar",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

   
   private boolean validarDataHora() {

    try {
        // Valida o formato da data
        java.time.format.DateTimeFormatter formatoData =
            java.time.format.DateTimeFormatter
                .ofPattern("dd/MM/uuuu")
                .withResolverStyle(
                    java.time.format.ResolverStyle.STRICT
                );

        java.time.LocalDate.parse(
            TextData.getText().trim(),
            formatoData
        );

        // Valida o formato da hora
        java.time.format.DateTimeFormatter formatoHora =
            java.time.format.DateTimeFormatter.ofPattern("HH:mm");

        java.time.LocalTime.parse(
            TextHora.getText().trim(),
            formatoHora
        );

        return true;

    } catch (java.time.format.DateTimeParseException erro) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Data ou hora inválida!\n\n"
            + "Data: utilize dd/MM/aaaa (ex: 20/12/2026).\n"
            + "Hora: utilize HH:mm (ex: 08:30).",
            "Erro de preenchimento",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );

        return false;
    }
}
    
    private void adicionarNaTabela(Medicao medicao) {

    javax.swing.table.DefaultTableModel modelo =
        (javax.swing.table.DefaultTableModel) Table.getModel();

    modelo.addRow(new Object[] {
        medicao.getData(),
        medicao.getHora(),
        medicao.getSistolica(),
        medicao.getDiastolica(),
        medicao.isEstresse()
    });
    }
   

   private void configurarAcessibilidade() {
       
       // ASSOCIAÇÃO DOS RÓTULOS AOS CAMPOS

    jLabel2.setLabelFor(TextData);

    jLabel3.setLabelFor(TextHora);

    jLabel5.setLabelFor(TextSistolica);

    jLabel6.setLabelFor(TextDiastolica);

    TextData.getAccessibleContext().setAccessibleName("Data da medição");
    TextData.getAccessibleContext().setAccessibleDescription(
        "Informe a data da medição."
    );

    TextHora.getAccessibleContext().setAccessibleName("Horário da medição");
    TextHora.getAccessibleContext().setAccessibleDescription(
        "Informe o horário da medição."
    );

    TextSistolica.getAccessibleContext().setAccessibleName("Pressão sistólica");
    TextSistolica.getAccessibleContext().setAccessibleDescription(
        "Informe a pressão máxima em números inteiros."
    );

    TextDiastolica.getAccessibleContext().setAccessibleName("Pressão diastólica");
    TextDiastolica.getAccessibleContext().setAccessibleDescription(
        "Informe a pressão mínima em números inteiros."
    );

    CheckEstresse.getAccessibleContext().setAccessibleDescription(
        "Marque se estava em situação de estresse durante a medição."
    );

    ButtonSalvar.getAccessibleContext().setAccessibleDescription(
        "Clique para salvar a medição."
    );

    Table.getAccessibleContext().setAccessibleDescription(
        "Exibe o histórico das medições de pressão arterial."
    );
}
   
   
private void configurarAtalhos() {

    // Atalho ALT + S para salvar
    getRootPane().getInputMap(
        javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW
    ).put(
        javax.swing.KeyStroke.getKeyStroke("alt S"),
        "salvar"
    );

    getRootPane().getActionMap().put("salvar",
        new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                ButtonSalvar.doClick();
            }
        }
    );

    // Atalho ALT + L para limpar os campos
    getRootPane().getInputMap(
        javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW
    ).put(
        javax.swing.KeyStroke.getKeyStroke("alt L"),
        "limpar"
    );

    getRootPane().getActionMap().put("limpar",
        new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                TextData.setText("");
                TextHora.setText("");
                TextSistolica.setText("");
                TextDiastolica.setText("");
                CheckEstresse.setSelected(false);

                TextData.requestFocusInWindow();
            }
        }
    );
}







    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        CheckEstresse = new javax.swing.JCheckBox();
        ButtonSalvar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table = new javax.swing.JTable();
        TextData = new javax.swing.JTextField();
        TextHora = new javax.swing.JTextField();
        TextSistolica = new javax.swing.JTextField();
        TextDiastolica = new javax.swing.JTextField();

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 2, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Aferi Melhor Idade");
        jLabel1.setToolTipText("Nome do App");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel2.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        jLabel2.setText("Data:");
        jLabel2.setToolTipText("Data da medição.");

        jLabel3.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        jLabel3.setText("Hora:");
        jLabel3.setToolTipText("Hora da medição.");

        jLabel5.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        jLabel5.setText("Pressão sistólica:");
        jLabel5.setToolTipText("Ela é o primeiro número ex: 120");

        jLabel6.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        jLabel6.setText("Pressão diastólica:");
        jLabel6.setToolTipText("ela é o segundo número ex: 80");

        CheckEstresse.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        CheckEstresse.setText("Estou em situação de estresse!");
        CheckEstresse.setToolTipText("Marque somente se estiver precionado, ameaçado ou além do seu limite abitual.");
        CheckEstresse.addActionListener(this::CheckEstresseActionPerformed);

        ButtonSalvar.setText("Salvar");
        ButtonSalvar.setToolTipText("Clique para salvar os infirmaçoes na tabela.");
        ButtonSalvar.addActionListener(this::ButtonSalvarActionPerformed);

        Table.setFont(new java.awt.Font("Arial", 2, 18)); // NOI18N
        Table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Data", "Hora", "Sistólica", "Diastólica", "Estresse"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        Table.setToolTipText("Tabela aonde é salvo as suas medições.");
        jScrollPane1.setViewportView(Table);

        TextData.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        TextData.setToolTipText("");

        TextHora.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N

        TextSistolica.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N

        TextDiastolica.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(CheckEstresse)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(TextData))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(TextHora))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(18, 18, 18)
                                .addComponent(TextSistolica))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(TextDiastolica))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(189, 189, 189)
                        .addComponent(ButtonSalvar)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(TextData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(TextHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(TextSistolica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(TextDiastolica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(CheckEstresse)
                .addGap(18, 18, 18)
                .addComponent(ButtonSalvar)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CheckEstresseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckEstresseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CheckEstresseActionPerformed

    private void ButtonSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonSalvarActionPerformed
       // Verifica se os campos estão vazios
    if (TextData.getText().trim().isEmpty()
            || TextHora.getText().trim().isEmpty()
            || TextSistolica.getText().trim().isEmpty()
            || TextDiastolica.getText().trim().isEmpty()) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Preencha todos os campos antes de salvar!",
            "Atenção",
            javax.swing.JOptionPane.WARNING_MESSAGE
        );
        return;
    }
    
    if (!validarDataHora()) {
        return;
    }

    try {

        // Converte os valores para números inteiros
        int sistolica = Integer.parseInt(TextSistolica.getText().trim());
        int diastolica = Integer.parseInt(TextDiastolica.getText().trim());

        // Verifica se os valores são positivos
        if (sistolica <= 0 || diastolica <= 0) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Informe valores de pressão maiores que zero!",
                "Valor inválido",
                javax.swing.JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Cria o objeto com os dados da medição
        Medicao medicao = new Medicao(
            TextData.getText().trim(),
            TextHora.getText().trim(),
            sistolica,
            diastolica,
            CheckEstresse.isSelected()
        );

        // Salva primeiro no arquivo Excel
        ArquivoExcel.salvar(medicao);

        // Depois adiciona na tabela da aplicação
        adicionarNaTabela(medicao);

        // Mensagem de confirmação
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Medição salva com sucesso!",
            "Sucesso",
            javax.swing.JOptionPane.INFORMATION_MESSAGE
        );

        // Limpa os campos
        TextData.setText("");
        TextHora.setText("");
        TextSistolica.setText("");
        TextDiastolica.setText("");
        CheckEstresse.setSelected(false);

        // Retorna o foco para o campo Data
        TextData.requestFocusInWindow();

    } catch (NumberFormatException erro) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "A pressão sistólica e diastólica devem conter apenas números inteiros!",
            "Erro de preenchimento",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
    } catch (java.io.IOException erro) {

    javax.swing.JOptionPane.showMessageDialog(
        this,
        "Não foi possível salvar a medição no Excel!\n"
        + erro.getMessage(),
        "Erro ao salvar",
        javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
    
    }//GEN-LAST:event_ButtonSalvarActionPerformed

   public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(() -> {
        new TelaAfericao().setVisible(true);
    });

}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonSalvar;
    private javax.swing.JCheckBox CheckEstresse;
    private javax.swing.JTable Table;
    private javax.swing.JTextField TextData;
    private javax.swing.JTextField TextDiastolica;
    private javax.swing.JTextField TextHora;
    private javax.swing.JTextField TextSistolica;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}