package com.financepro.financepro.pdf;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class WatermarkPageEvent
        extends PdfPageEventHelper {

    @Override
    public void onEndPage(
            PdfWriter writer,
            Document document){

        PdfContentByte canvas =
                writer.getDirectContentUnder();

        Font font =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        60,
                        BaseColor.LIGHT_GRAY);

        Phrase watermark =
                new Phrase(
                        "FINANCEPRO",
                        font);

        ColumnText.showTextAligned(
                canvas,
                Element.ALIGN_CENTER,
                watermark,
                300,
                420,
                45);
    }
}