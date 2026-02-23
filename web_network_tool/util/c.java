package com.xunmeng.pinduoduo.web_network_tool.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    public static String a(InputStream inputStream, Charset charset) throws IOException {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        b(inputStream, stringBuilderWriter, charset);
        return stringBuilderWriter.toString();
    }

    public static void b(InputStream inputStream, Writer writer, Charset charset) throws IOException {
        c(new InputStreamReader(inputStream, b.b(charset)), writer);
    }

    public static long d(Reader reader, Writer writer) throws IOException {
        return e(reader, writer, new char[4096]);
    }

    public static long e(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j = 0;
        while (true) {
            int read = reader.read(cArr);
            if (-1 != read) {
                writer.write(cArr, 0, read);
                j += read;
            } else {
                return j;
            }
        }
    }

    public static int c(Reader reader, Writer writer) throws IOException {
        long d = d(reader, writer);
        if (d > 2147483647L) {
            return -1;
        }
        return (int) d;
    }
}
