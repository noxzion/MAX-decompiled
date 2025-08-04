package defpackage;

import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public final class gd5 {
    public final bf5 a;
    public File b;
    public File c;
    public File d;
    public File e;
    public File f;
    public File g;
    public File h;
    public File i;
    public List j;

    public gd5(bf5 bf5Var) {
        this.a = bf5Var;
    }

    public final File a(xv0 xv0Var) {
        int iOrdinal = xv0Var.ordinal();
        bf5 bf5Var = this.a;
        switch (iOrdinal) {
            case 0:
                if (this.b == null) {
                    this.b = new File(((mg5) bf5Var).b());
                }
                return this.b;
            case 1:
                if (this.d == null) {
                    this.d = ((mg5) bf5Var).m();
                }
                return this.d;
            case 2:
                if (this.e == null) {
                    mg5 mg5Var = (mg5) bf5Var;
                    mg5Var.getClass();
                    this.e = mg5.g(mg5Var.b(), "audioCache");
                }
                return this.e;
            case 3:
                if (this.g == null) {
                    mg5 mg5Var2 = (mg5) bf5Var;
                    mg5Var2.getClass();
                    this.g = mg5.g(mg5Var2.b(), "gifCache");
                }
                return this.g;
            case 4:
                if (this.f == null) {
                    mg5 mg5Var3 = (mg5) bf5Var;
                    mg5Var3.getClass();
                    this.f = mg5.g(mg5Var3.b(), "stickerCache");
                }
                return this.f;
            case 5:
                if (this.c == null) {
                    mg5 mg5Var4 = (mg5) bf5Var;
                    mg5Var4.getClass();
                    this.c = mg5.g(mg5Var4.b(), "upload");
                }
                return this.c;
            case 6:
                if (this.h == null) {
                    mg5 mg5Var5 = (mg5) bf5Var;
                    mg5Var5.getClass();
                    this.h = mg5.g(mg5Var5.b(), "exo_files_cache");
                }
                return this.h;
            case 7:
                if (this.i == null) {
                    mg5 mg5Var6 = (mg5) bf5Var;
                    mg5Var6.getClass();
                    this.i = mg5.g(mg5Var6.b(), "videoCache");
                }
                return this.i;
            default:
                return null;
        }
    }
}
