package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class if5 extends hf5 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ lf5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if5(lf5 lf5Var, File file) {
        super(file);
        this.f = lf5Var;
    }

    @Override // defpackage.mf5
    public final File a() {
        int i;
        boolean z = this.e;
        lf5 lf5Var = this.f;
        File file = this.a;
        if (!z && this.c == null) {
            ((nf5) lf5Var.X).getClass();
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null) {
                ((nf5) lf5Var.X).getClass();
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr != null && (i = this.d) < fileArr.length) {
            this.d = i + 1;
            return fileArr[i];
        }
        if (this.b) {
            ((nf5) lf5Var.X).getClass();
            return null;
        }
        this.b = true;
        return file;
    }
}
