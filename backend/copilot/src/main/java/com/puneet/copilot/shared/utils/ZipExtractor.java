package com.puneet.copilot.shared.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ZipExtractor {

    public static int countFiles( MultipartFile file ) throws IOException {
        int count =0;

        try(ZipInputStream zis = new ZipInputStream(file.getInputStream())){

            ZipEntry zipEntry;

            while ((zipEntry =  zis.getNextEntry())!=null){
                if(!zipEntry.isDirectory()){
                    count++;
                }
            }

        }

        return count;
    }
}
