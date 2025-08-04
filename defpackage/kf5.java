package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class kf5 extends hf5 {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ lf5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf5(lf5 lf5Var, File file) {
        super(file);
        this.e = lf5Var;
    }

    @Override // defpackage.mf5
    public final File a() {
        boolean z = this.b;
        lf5 lf5Var = this.e;
        File file = this.a;
        if (!z) {
            ((nf5) lf5Var.X).getClass();
            this.b = true;
            return file;
        }
        File[] fileArr = this.c;
        if (fileArr != null && this.d >= fileArr.length) {
            ((nf5) lf5Var.X).getClass();
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null) {
                ((nf5) lf5Var.X).getClass();
            }
            File[] fileArr2 = this.c;
            if (fileArr2 == null || fileArr2.length == 0) {
                ((nf5) lf5Var.X).getClass();
                return null;
            }
        }
        File[] fileArr3 = this.c;
        int i = this.d;
        this.d = i + 1;
        return fileArr3[i];
    }
}
