package com.example.etl.schema;

import org.datavec.api.records.reader.RecordReader;
import org.datavec.api.transform.ColumnType;
import org.datavec.api.transform.metadata.ColumnMetaData;
import org.datavec.api.transform.schema.Schema;
import org.joda.time.DateTimeZone;
import java.util.Arrays;

public class SchemaExample {


    public static void main(String[] args) {
        Schema schema = new Schema.Builder()
                .addColumnString("customerID")
                .addColumnString("email")
                .addColumnInteger("age")
                .addColumnDouble("accountBalanceUSD", 0.0, null, false, false)
                .addColumnCategorical("country", Arrays.asList("USA", "CAN", "GBR", "DEU", "FRA"))
                .addColumnTime("registrationDate", DateTimeZone.UTC)
                .addColumnCategorical("tier", Arrays.asList("bronze", "silver", "gold", "platinum"))
                .build();

        System.out.println(schema);


        int n = schema.numColumns();                         // number of columns
        String name = schema.getName(0);                     // name of column 0
        System.out.println(name);
        ColumnType type = schema.getType("customerID");      // type by name
        System.out.println(type);
        ColumnMetaData meta = schema.getMetaData("age");     // full metadata
        System.out.println(meta);
        int idx = schema.getIndexOfColumn("email");          // index by name
        System.out.println(idx);
        boolean exists = schema.hasColumn("missingCol");     // existence check
        System.out.println(exists);


        // Serialize
        String json = schema.toJson();
        System.out.println(json);
        String yaml = schema.toYaml();
        System.out.println(yaml);

        // Deserialize
        Schema reloaded = Schema.fromJson(json);
        Schema reloadedYaml = Schema.fromYaml(yaml);


    }


}
