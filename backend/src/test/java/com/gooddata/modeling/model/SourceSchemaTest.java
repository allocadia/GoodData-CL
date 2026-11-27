package com.gooddata.modeling.model;

import com.thoughtworks.xstream.security.ForbiddenClassException;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class SourceSchemaTest {

    private static InputStream stream(String xml) throws Exception {
        return new ByteArrayInputStream(xml.getBytes("utf8"));
    }

    @Test
    public void readsSchemaConfig() throws Exception {
        SourceSchema schema = SourceSchema.createSchema(stream(
                "<schema><name>Quotes</name><columns>" +
                        "<column><name>ID</name><title>Id</title><ldmType>CONNECTION_POINT</ldmType></column>" +
                        "<column><name>PRICE</name><title>Price</title><ldmType>FACT</ldmType></column>" +
                        "</columns></schema>"));

        assertEquals(2, schema.getColumns().size());
        assertEquals("FACT", schema.getColumns().get(1).getLdmType());
    }

    @Test
    public void roundTripsThroughXml() throws Exception {
        SourceSchema schema = SourceSchema.createSchema("quotes");
        schema.addColumn(new SourceColumn("id", "CONNECTION_POINT", "Id"));
        schema.addColumn(new SourceColumn("price", "FACT", "Price", "Facts"));

        SourceSchema copy = SourceSchema.createSchema(stream(schema.toXml()));

        assertEquals(schema.getName(), copy.getName());
        assertEquals(2, copy.getColumns().size());
        assertEquals(schema.getColumns().get(1).getName(), copy.getColumns().get(1).getName());
        assertEquals(schema.getColumns().get(1).getFolder(), copy.getColumns().get(1).getFolder());
    }

    @Test
    public void rejectsTypesOutsideTheSchema() throws Exception {
        String xml = "<schema><name>x</name><columns>" +
                "<java.lang.ProcessBuilder><command><string>id</string></command></java.lang.ProcessBuilder>" +
                "</columns></schema>";
        try {
            SourceSchema.createSchema(stream(xml));
            fail("A type outside the schema must not be deserialized");
        } catch (RuntimeException e) {
            boolean forbidden = false;
            for (Throwable t = e; t != null; t = t.getCause()) {
                forbidden |= t instanceof ForbiddenClassException;
            }
            assertTrue("Expected ForbiddenClassException but got " + e, forbidden);
        }
    }
}
