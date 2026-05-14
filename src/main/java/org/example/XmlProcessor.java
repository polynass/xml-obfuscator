package org.example;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import java.io.File;

public class XmlProcessor {

    public static void process(
            String inputFile,
            String outputFile,
            boolean obfuscateMode
    ) throws Exception {

        File file = new File(inputFile);

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        DocumentBuilder builder =
                factory.newDocumentBuilder();

        Document document = builder.parse(file);

        NodeList nodes = document.getElementsByTagName("*");

        for (int i = 0; i < nodes.getLength(); i++) {

            Node node = nodes.item(i);

            if (node.getNodeType() == Node.ELEMENT_NODE) {

                Node child = node.getFirstChild();

                if (child != null &&
                        child.getNodeType() == Node.TEXT_NODE) {

                    String text = child.getTextContent().trim();

                    if (!text.isEmpty()) {

                        String processed;

                        if (obfuscateMode) {
                            processed =
                                    Obfuscator.obfuscate(text);
                        } else {
                            processed =
                                    Obfuscator.unobfuscate(text);
                        }

                        child.setTextContent(processed);
                    }
                }
            }
        }

        TransformerFactory transformerFactory =
                TransformerFactory.newInstance();

        Transformer transformer =
                transformerFactory.newTransformer();

        transformer.setOutputProperty(
                OutputKeys.INDENT,
                "yes"
        );

        DOMSource source = new DOMSource(document);

        StreamResult result =
                new StreamResult(new File(outputFile));

        transformer.transform(source, result);
    }
}