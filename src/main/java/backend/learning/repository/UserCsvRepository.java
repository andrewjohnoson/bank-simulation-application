package backend.learning.repository;

import backend.learning.model.UserCsv;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Repository
public class UserCsvRepository {

    @Value("${file.users}")
    private String filePath;

    private final CsvMapper mapper;
    private final CsvSchema schema;

    @Autowired
    public UserCsvRepository(CsvMapper mapper) {
        this.mapper = mapper;
        this.schema = mapper.schemaFor(UserCsv.class).withHeader();
    }

    public List<UserCsv> getUserCsv() throws IOException {
        try (MappingIterator<UserCsv> it = mapper.readerFor(UserCsv.class)
                .with(schema)
                .readValues(new File(filePath))) {

            return it.readAll();
        }
    }

    public void writeUserCsv(List<UserCsv> userList) throws IOException {
        mapper.writer(schema).writeValue(new File(filePath), userList);
    }
}
