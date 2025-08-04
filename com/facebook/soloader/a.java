package com.facebook.soloader;

import defpackage.be5;
import defpackage.c75;
import defpackage.ibe;
import defpackage.je0;
import defpackage.uue;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public final class a extends e {
    public final boolean X;
    public final File Y;
    public final int Z;
    public c75[] a;
    public final ZipFile b;
    public final uue c;
    public final /* synthetic */ je0 o;

    public a(je0 je0Var, je0 je0Var2, boolean z) {
        this.o = je0Var;
        this.b = new ZipFile(je0Var.e);
        this.c = je0Var2;
        this.X = z;
        this.Y = new File(je0Var.d.getApplicationInfo().nativeLibraryDir);
        this.Z = je0Var.g;
    }

    public final c75[] S() {
        c75[] c75VarArr = this.a;
        if (c75VarArr != null) {
            return c75VarArr;
        }
        c75[] c75VarArrO = o();
        this.a = c75VarArrO;
        if (this.X || (this.Z & 1) == 0) {
            return c75VarArrO;
        }
        for (c75 c75Var : c75VarArrO) {
            ZipEntry zipEntry = c75Var.o;
            zipEntry.getName();
            File file = this.Y;
            File file2 = new File(file, (String) c75Var.b);
            try {
                if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                    if (file2.isFile()) {
                        if (file2.length() != zipEntry.getSize()) {
                            file2.toString();
                        }
                    }
                    return this.a;
                }
                continue;
            } catch (IOException e) {
                e.toString();
            }
        }
        c75[] c75VarArr2 = new c75[0];
        this.a = c75VarArr2;
        return c75VarArr2;
    }

    @Override // com.facebook.soloader.e, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // com.facebook.soloader.e
    public final ibe[] m() {
        return S();
    }

    @Override // com.facebook.soloader.e
    public final void n(File file) throws IOException {
        byte[] bArr = new byte[32768];
        for (c75 c75Var : S()) {
            InputStream inputStream = this.b.getInputStream(c75Var.o);
            try {
                be5 be5Var = new be5(c75Var, 2, inputStream);
                inputStream = null;
                try {
                    e.a(be5Var, bArr, file);
                    be5Var.close();
                } finally {
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        }
    }

    public final c75[] o() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap map = new HashMap();
        Pattern patternCompile = Pattern.compile(this.o.f);
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        Enumeration<? extends ZipEntry> enumerationEntries = this.b.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                int i = 0;
                while (true) {
                    if (i >= supportedAbis.length) {
                        i = -1;
                        break;
                    }
                    String str = supportedAbis[i];
                    if (str != null && strGroup.equals(str)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    linkedHashSet.add(strGroup);
                    c75 c75Var = (c75) map.get(strGroup2);
                    if (c75Var == null || i < c75Var.X) {
                        map.put(strGroup2, new c75(strGroup2, zipEntryNextElement, i));
                    }
                }
            }
        }
        this.c.getClass();
        c75[] c75VarArr = (c75[]) map.values().toArray(new c75[map.size()]);
        Arrays.sort(c75VarArr);
        return c75VarArr;
    }
}
