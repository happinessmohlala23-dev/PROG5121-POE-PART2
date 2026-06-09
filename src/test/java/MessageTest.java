/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */ import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Lethabo
 */
public class MessageTest {

    @Test
    void testConstructorAndGetters() {
        Message message = new Message(
                1001L,
                1,
                "John",
                "Hello World",
                "ABC123"
        );

        assertEquals(1001L, message.getMessageId());
        assertEquals(1, message.getMessageNumber());
        assertEquals("John", message.getRecipient());
        assertEquals("Hello World", message.getMessageText());
        assertEquals("ABC123", message.getMessageHash());
        assertEquals("Pending", message.getStatus());
    }

    @Test
    void testSetters() {
        Message message = new Message(1001L, 1, "John", "Hello", "HASH");

        message.setRecipient("Mary");
        message.setMessageText("Updated Message");
        message.setStatus("Sent");

        assertEquals("Mary", message.getRecipient());
        assertEquals("Updated Message", message.getMessageText());
        assertEquals("Sent", message.getStatus());
    }

    @Test
    void testMessageLength() {
        Message message = new Message(1001L, 1, "John", "Hello", "HASH");

        assertEquals(5, message.getMessageLength());
    }

    @Test
    void testStatusChecks() {
        Message message = new Message(1001L, 1, "John", "Hello", "HASH");

        assertTrue(message.isPending());

        message.setStatus("Sent");
        assertTrue(message.isSent());

        message.setStatus("Stored");
        assertTrue(message.isStored());

        message.setStatus("Disregard");
        assertTrue(message.isDisregarded());
    }

    @Test
    void testShortMessage() {
        Message message = new Message(
                1001L,
                1,
                "John",
                "This is a very long message for testing purposes",
                "HASH"
        );

        assertEquals(
                "This is a ...",
                message.getShortMessage(10)
        );
    }

    @Test
    void testContainsKeyword() {
        Message message = new Message(
                1001L,
                1,
                "John",
                "Java Programming Language",
                "HASH"
        );

        assertTrue(message.containsKeyword("java"));
        assertTrue(message.containsKeyword("PROGRAMMING"));
        assertFalse(message.containsKeyword("python"));
    }

    @Test
    void testCurrentSender() {
        Message.setCurrentSender("Alice");

        Message message = new Message(
                1001L,
                1,
                "John",
                "Hello",
                "HASH"
        );

        assertEquals("Alice", message.getSender());
    }

    @Test
    void testEquals() {
        Message msg1 = new Message(
                1001L,
                1,
                "John",
                "Hello",
                "HASH123"
        );

        Message msg2 = new Message(
                1001L,
                2,
                "Mary",
                "Different Text",
                "HASH123"
        );

        assertEquals(msg1, msg2);
    }

    @Test
    void testNotEquals() {
        Message msg1 = new Message(
                1001L,
                1,
                "John",
                "Hello",
                "HASH123"
        );

        Message msg2 = new Message(
                1002L,
                1,
                "John",
                "Hello",
                "HASH123"
        );

        assertNotEquals(msg1, msg2);
    }

    @Test
    void testHashCode() {
        Message msg1 = new Message(
                1001L,
                1,
                "John",
                "Hello",
                "HASH123"
        );

        Message msg2 = new Message(
                1001L,
                2,
                "Mary",
                "Different",
                "HASH123"
        );

        assertEquals(msg1.hashCode(), msg2.hashCode());
    }

    @Test
    void testToString() {
        Message message = new Message(
                1001L,
                1,
                "John",
                "Hello World",
                "HASH"
        );

        String result = message.toString();

        assertTrue(result.contains("Pending"));
        assertTrue(result.contains("John"));
    }

    @Test
    void testFormattedDetails() {
        Message.setCurrentSender("Alice");

        Message message = new Message(
                1001L,
                1,
                "John",
                "Hello World",
                "HASH"
        );

        String details = message.getFormattedDetails();

        assertTrue(details.contains("1001"));
        assertTrue(details.contains("Alice"));
        assertTrue(details.contains("John"));
        assertTrue(details.contains("Hello World"));
    }
}