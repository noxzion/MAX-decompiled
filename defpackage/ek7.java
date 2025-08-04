package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class ek7 extends mrd {
    public final /* synthetic */ tr6 Y;
    public final /* synthetic */ gk7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek7(gk7 gk7Var, ah0 ah0Var, c5b c5bVar, z4b z4bVar, tr6 tr6Var) {
        super(ah0Var, c5bVar, z4bVar, "LocalExifThumbnailProducer");
        this.Z = gk7Var;
        this.Y = tr6Var;
    }

    @Override // defpackage.mrd
    public final void b(Object obj) {
        ax4.d((ax4) obj);
    }

    @Override // defpackage.mrd
    public final Map c(Object obj) {
        return at6.a("createdThumbnail", Boolean.toString(((ax4) obj) != null));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[Catch: IOException -> 0x000f, StackOverflowError -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x000f, StackOverflowError -> 0x004c, blocks: (B:5:0x0011, B:7:0x001c, B:9:0x0022, B:10:0x0028, B:12:0x0034, B:16:0x003e), top: B:70:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000f  */
    @Override // defpackage.mrd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek7.d():java.lang.Object");
    }
}
