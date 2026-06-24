package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class AppTest {
    @Test
    @Tag("smoke")
    public void ShouldInsertTrue(){
        int x=10,y=8;
        OperationArithemetic oa=new OperationArithemetic(x, y);
        if(x>=0 && y>=0){
            if(x-y >=0){
                assertEquals(2, oa.SousTractionPositive());
            }else{
                assertEquals(0, oa.SousTractionPositive());
            }
        }else{
            assertThrows(RuntimeException.class,()->oa.SousTractionPositive());
        }
    }
    @ParameterizedTest // utiliser les jeux de données
    @CsvFileSource(resources ="./resource/jdd.csv",numLinesToSkip = 1)
    @Tags({@Tag("smoke"),@Tag("regression")})
    public void JddTest(int x, int y,String resultat){
        OperationArithemetic oa=new OperationArithemetic(x, y);
        if(x>=0 && y>=0){
            assertEquals(Integer.parseInt(resultat), oa.SousTractionPositive());
        }else{
            assertThrows(RuntimeException.class,()->oa.SousTractionPositive());
        }
    }
}
