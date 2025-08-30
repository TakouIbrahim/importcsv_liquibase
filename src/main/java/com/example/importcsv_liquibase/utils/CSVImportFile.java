package com.example.importcsv_liquibase.utils;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvParser;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;


@Slf4j
public class CSVImportFile {

    /**
     * Lecture des fichiers CSV et mapping vers une liste d'objets donnés en paramètre
     * @param fileName Nom du fichier à lire
     * @param bytes Le fichier à lire
     * @param clazz
     * @param <T>
     * @return La liste des objets de type <T>
     */
    public static <T> List<T> readObjects(String fileName, byte[] bytes, Class<T> clazz) {
        try {
            CsvMapper mapper = new CsvMapper();

            // enregistre le module JAVATIME pour la prise en compte des dates
            mapper.registerModule(new JavaTimeModule());
            mapper.enable(CsvParser.Feature.TRIM_SPACES);

            // Activer l'option pour ignorer les lignes vides
            mapper.enable(CsvParser.Feature.SKIP_EMPTY_LINES);
            CsvSchema bootstrapSchema = mapper
                    .schemaFor(clazz)
                    .withColumnSeparator(',')
                    .withHeader();

            MappingIterator<T> readValues = mapper.readerFor(clazz).with(bootstrapSchema).readValues(bytes);
            return readValues.readAll();
        } catch (Exception e) {
            log.error("Error occurred while loading object list from file " + fileName, e);
            return Collections.emptyList();
        }
    }
}
