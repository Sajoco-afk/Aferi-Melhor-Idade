

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ArquivoExcel {

    public static void salvar(Medicao medicao) throws IOException {

        File arquivo = new File("medicoes.xlsx");

        XSSFWorkbook workbook;

        // Abre a planilha existente ou cria uma nova
        if (arquivo.exists()) {

            try (FileInputStream entrada =
                    new FileInputStream(arquivo)) {

                workbook = new XSSFWorkbook(entrada);
            }

        } else {
            workbook = new XSSFWorkbook();
        }

        try (XSSFWorkbook planilha = workbook) {

            Sheet sheet = planilha.getSheet("Medições");

            if (sheet == null) {
                sheet = planilha.createSheet("Medições");
            }

            // Cria o cabeçalho caso a planilha esteja vazia
            if (sheet.getPhysicalNumberOfRows() == 0) {

                Row cabecalho = sheet.createRow(0);

                String[] colunas = {
                    "Data", "Hora", "Sistólica",
                    "Diastólica", "Estresse"
                };

                CellStyle estilo = planilha.createCellStyle();
                Font fonte = planilha.createFont();
                fonte.setBold(true);
                estilo.setFont(fonte);

                for (int i = 0; i < colunas.length; i++) {
                    Cell celula = cabecalho.createCell(i);
                    celula.setCellValue(colunas[i]);
                    celula.setCellStyle(estilo);
                }
            }

            // Localiza a próxima linha disponível
            int numeroLinha = sheet.getLastRowNum() + 1;

            Row linha = sheet.createRow(numeroLinha);

            linha.createCell(0).setCellValue(medicao.getData());
            linha.createCell(1).setCellValue(medicao.getHora());
            linha.createCell(2).setCellValue(medicao.getSistolica());
            linha.createCell(3).setCellValue(medicao.getDiastolica());

            linha.createCell(4).setCellValue(
                medicao.isEstresse() ? "Sim" : "Não"
            );

            // Ajusta a largura das colunas
            for (int i = 0; i < 5; i++) {
                sheet.autoSizeColumn(i);
            }

            // Grava o arquivo Excel
            try (FileOutputStream saida =
                    new FileOutputStream(arquivo)) {

                planilha.write(saida);
            }
        }
    }
    
public static java.util.ArrayList<Medicao> carregar() throws java.io.IOException {

    java.util.ArrayList<Medicao> medicoes =
            new java.util.ArrayList<>();

    java.io.File arquivo = new java.io.File("medicoes.xlsx");

    // Se o arquivo ainda não existe, retorna uma lista vazia
    if (!arquivo.exists()) {
        return medicoes;
    }

    try (java.io.FileInputStream entrada =
            new java.io.FileInputStream(arquivo);

         org.apache.poi.xssf.usermodel.XSSFWorkbook workbook =
            new org.apache.poi.xssf.usermodel.XSSFWorkbook(entrada)) {

        org.apache.poi.ss.usermodel.Sheet sheet =
                workbook.getSheet("Medições");

        if (sheet == null) {
            return medicoes;
        }

        org.apache.poi.ss.usermodel.DataFormatter formatador =
                new org.apache.poi.ss.usermodel.DataFormatter();

        // Começa na linha 1, pois a linha 0 contém os títulos
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            org.apache.poi.ss.usermodel.Row linha =
                    sheet.getRow(i);

            if (linha == null) {
                continue;
            }

            String data = formatador.formatCellValue(
                    linha.getCell(0));

            String hora = formatador.formatCellValue(
                    linha.getCell(1));

            String sistolicaTexto = formatador.formatCellValue(
                    linha.getCell(2));

            String diastolicaTexto = formatador.formatCellValue(
                    linha.getCell(3));

            String estresseTexto = formatador.formatCellValue(
                    linha.getCell(4));

            // Ignora linhas incompletas
            if (data.isEmpty() || hora.isEmpty()
                    || sistolicaTexto.isEmpty()
                    || diastolicaTexto.isEmpty()) {
                continue;
            }

            int sistolica = (int) Double.parseDouble(sistolicaTexto);
            int diastolica = (int) Double.parseDouble(diastolicaTexto);

            boolean estresse =
                    estresseTexto.equalsIgnoreCase("Sim")
                    || estresseTexto.equalsIgnoreCase("true");

            Medicao medicao = new Medicao(
                    data,
                    hora,
                    sistolica,
                    diastolica,
                    estresse
            );

            medicoes.add(medicao);
        }
    }

    return medicoes;
    }
}
