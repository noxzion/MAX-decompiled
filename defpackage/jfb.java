package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final /* synthetic */ class jfb implements u16 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ taf o;

    public /* synthetic */ jfb(long j, lyd lydVar, boolean z) {
        this.b = j;
        this.o = lydVar;
        this.c = z;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                int iOrdinal = ((jba) obj).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                    fgb fgbVar = (fgb) this.o;
                    xs7.E(fgbVar.a, null, null, new agb(fgbVar, this.b, this.c, null), 3);
                } else if (iOrdinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return jue.a;
            default:
                osd osdVar = (osd) obj;
                String str = osdVar.w0;
                if (str == null) {
                    str = "";
                }
                if (str.length() == 0) {
                    str = osdVar.o;
                }
                String str2 = str;
                String str3 = ((kb5) ((jb5) ((lyd) this.o).w0.getValue())).v() ? osdVar.D0 : null;
                long j = this.b;
                boolean z = this.c;
                long j2 = osdVar.a;
                return new ktd(osdVar.a, j, osdVar.z0, str2, osdVar.A0, str3, 0, 0, false, false, z ? Math.abs(j) - j2 : j2, 4032);
        }
    }

    public /* synthetic */ jfb(fgb fgbVar, long j, boolean z) {
        this.o = fgbVar;
        this.b = j;
        this.c = z;
    }
}
