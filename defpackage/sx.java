package defpackage;

import com.google.android.exoplayer2.ParserException;

/* loaded from: classes.dex */
public final class sx {
    public final /* synthetic */ int a = 1;
    public final int b;
    public int c;
    public int d;
    public long e;
    public final boolean f;
    public int g;
    public int h;
    public final Object i;
    public final Object j;

    public sx(yze yzeVar, yze yzeVar2, boolean z) throws ParserException {
        this.j = yzeVar;
        this.i = yzeVar2;
        this.f = z;
        yzeVar2.H(12);
        this.b = yzeVar2.y();
        yzeVar.H(12);
        this.h = yzeVar.y();
        swb.f("first_chunk must be 1", yzeVar.h() == 1);
        this.c = -1;
    }

    public final boolean a() {
        switch (this.a) {
            case 0:
                int i = this.c + 1;
                this.c = i;
                if (i != this.b) {
                    boolean z = this.f;
                    yze yzeVar = (yze) this.i;
                    this.e = z ? yzeVar.z() : yzeVar.w();
                    if (this.c == this.g) {
                        yze yzeVar2 = (yze) this.j;
                        this.d = yzeVar2.y();
                        yzeVar2.I(4);
                        int i2 = this.h - 1;
                        this.h = i2;
                        this.g = i2 > 0 ? yzeVar2.y() - 1 : -1;
                        break;
                    }
                }
                break;
            default:
                int i3 = this.c + 1;
                this.c = i3;
                if (i3 != this.b) {
                    boolean z2 = this.f;
                    ija ijaVar = (ija) this.i;
                    this.e = z2 ? ijaVar.z() : ijaVar.w();
                    if (this.c == this.g) {
                        ija ijaVar2 = (ija) this.j;
                        this.d = ijaVar2.y();
                        ijaVar2.H(4);
                        int i4 = this.h - 1;
                        this.h = i4;
                        this.g = i4 > 0 ? ijaVar2.y() - 1 : -1;
                        break;
                    }
                }
                break;
        }
        return true;
    }

    public sx(ija ijaVar, ija ijaVar2, boolean z) throws androidx.media3.common.ParserException {
        this.j = ijaVar;
        this.i = ijaVar2;
        this.f = z;
        ijaVar2.G(12);
        this.b = ijaVar2.y();
        ijaVar.G(12);
        this.h = ijaVar.y();
        oyb.e("first_chunk must be 1", ijaVar.g() == 1);
        this.c = -1;
    }
}
