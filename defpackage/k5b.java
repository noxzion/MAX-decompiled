package defpackage;

import java.util.Collections;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class k5b extends ol implements qce, tna {
    public final String X;
    public final String Y;
    public final long Z;
    public final String o;
    public final d10 w0;
    public final String x0;
    public final String y0;
    public final int z0;

    public k5b(long j, String str, String str2, String str3, long j2, d10 d10Var, String str4, String str5, int i) {
        super(j);
        this.o = str;
        this.X = str2;
        this.Y = str3;
        this.Z = j2;
        this.w0 = d10Var;
        this.x0 = str4;
        this.y0 = str5;
        this.z0 = i;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        h6b h6bVar = (h6b) lbeVar;
        ((j2b) r()).a.l("user.deviceAvatarPath", null);
        n().u(Collections.singletonList(h6bVar.c));
        tt0 tt0VarL = l();
        uj3 uj3Var = h6bVar.c;
        long j = this.a;
        tt0VarL.c(new mab(j, uj3Var));
        if (this.Z != 0) {
            l().c(new m5b(j, h6bVar.c.Y));
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (!iu7.F(uaeVar.b)) {
            f();
        }
        l().c(new iab(uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.Profile profile = new Tasks.Profile();
        profile.requestId = this.a;
        profile.photoId = this.Z;
        String str = this.o;
        if (str != null && str.length() != 0) {
            profile.firstName = str;
        }
        String str2 = this.X;
        if (str2 != null && str2.length() != 0) {
            profile.lastName = str2;
        }
        String str3 = this.Y;
        if (str3 != null && str3.length() != 0) {
            profile.photoToken = str3;
        }
        String str4 = this.x0;
        if (str4 != null && str4.length() != 0) {
            profile.description = str4;
        }
        String str5 = this.y0;
        if (str5 != null && str5.length() != 0) {
            profile.link = str5;
        }
        int i = this.z0;
        if (hr1.e(i).length() != 0) {
            profile.avatarType = hr1.e(i);
        }
        d10 d10Var = this.w0;
        if (d10Var != null) {
            Tasks.Rect rect = new Tasks.Rect();
            rect.left = d10Var.b;
            rect.top = d10Var.c;
            rect.right = d10Var.d;
            rect.bottom = d10Var.e;
            profile.crop = rect;
        }
        return gr8.toByteArray(profile);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.X;
    }

    @Override // defpackage.ol
    public final ibe i() {
        String str = this.y0;
        return new bm9(this.z0, this.Z, this.w0, this.o, this.X, this.Y, this.x0, str);
    }
}
