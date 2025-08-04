package com.facebook.soloader;

import android.os.Trace;
import defpackage.at4;
import defpackage.bt4;
import defpackage.d49;
import defpackage.js;
import defpackage.swb;
import java.io.FileInputStream;
import java.nio.channels.ClosedByInterruptException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract class d {
    static {
        new ReentrantReadWriteLock();
    }

    public static String[] a(String str, at4 at4Var) {
        String[] strArrJ;
        if (SoLoader.a) {
            Api18TraceUtils.a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        try {
            try {
                if (at4Var instanceof bt4) {
                    bt4 bt4Var = (bt4) at4Var;
                    int i = 0;
                    while (true) {
                        try {
                            strArrJ = js.j(bt4Var);
                            break;
                        } catch (ClosedByInterruptException e) {
                            i++;
                            if (i > 4) {
                                throw e;
                            }
                            Thread.interrupted();
                            FileInputStream fileInputStream = new FileInputStream(bt4Var.a);
                            bt4Var.b = fileInputStream;
                            bt4Var.c = fileInputStream.getChannel();
                        }
                    }
                } else {
                    strArrJ = js.j(at4Var);
                }
                return strArrJ;
            } catch (d49 e2) {
                throw swb.l(str, e2);
            }
        } finally {
            if (SoLoader.a) {
                Trace.endSection();
            }
        }
    }
}
