import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

class MyArrayListTest {

    MyArrayList list ;
    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        list = new MyArrayList();

    }


    @Test
    void list_IsEmpty(){
        Assertions.assertTrue(list.IsEmpty());
    }

    @Test
    void list_canAdd(){
        assertFalse(list.add("adedotun"));
    }
    @Test
    void list_canAddMultipleElements(){
        list.add("adedotun");
        list.add("ade");
        list.add("adedotun");
        assertFalse(list.IsEmpty());
        assertEquals(3,list.size());
    }

    @Test
    void list_canaddELementAtASpecificIndex(){
        list.add(4,"adedotun");
        assertEquals(5,list.size());
    }

    @Test
    void list_canaddMultipleElementsAtASpecificIndex(){
        list.add(4,"adedotun");
        list.add(6,"Nike");
        assertEquals(7,list.size());
    }
    @Test
    void list_canKeepAddingTillForever(){
        list.add("adedotun");
        list.add("not");
        list.add("Nike");
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        assertEquals(6,list.size());
    }
    @Test
    void list_canClearAllElementsAndReturnSizeToZero(){
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.clear();
        Assertions.assertEquals(0, list.size());
    }

    @Test
    void list_returnsBooleanIfItContainsAnItem(){
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("npc");
        Assertions.assertTrue(list.contain("npc"));

    }
    @Test
    void list_returnsBooleanIfItDoesNotContainsAnItem(){
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");


        Assertions.assertFalse(list.contain("npc"));

    }

    @Test
    void ListReturnsElementAtAParticularIndex(){
        list.add("adedotun");
        list.add("ade");
        list.add("nike");
        list.add("dotun");
        Assertions.assertEquals("nike", list.get(2));
    }
    @Test
    void list_ReturnsIndexOfAnElement(){
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("ade");
        Assertions.assertEquals(3, list.indexOf("ade"));
    }



    @Test
    void list_DoesNotReturnsIndexOfAnElement(){
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("ade");
        Assertions.assertEquals(-1, list.indexOf("ade1"));
    }


    @Test
    void list_CanRemove(){
        list.add("new");
        list.add("adedotun");
        list.add("adedotun");
        list.add("newseason");
        Assertions.assertEquals("newseason", list.remove(3));
    }

    @Test
    void list_CanRemove2(){
        list.add("new");
        list.add("adedotun");
        list.add("adedotun");
        list.add("newseason");
        list.add("adedotun");
        Assertions.assertEquals("adedotun", list.remove(4));
    }


    @Test
    void list_canSetAnIndexToElemment(){
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        assertEquals("adedotun",list.set(3,"niyi"));
    }

    @Test
    void list_canClone(){
        String[] newList = {"adedotun","adedotun","adedotun","adedotun"};
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        list.add("adedotun");
        Assertions.assertArrayEquals((Object[]) newList, (Object[]) list.cloned());
    }






}