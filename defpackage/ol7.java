package defpackage;

import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ol7 implements Serializable {
    public final int A0;
    public final boolean B0;
    public final boolean C0;
    public final boolean D0;
    public final boolean E0;
    public final boolean F0;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean o;
    public final boolean w0;
    public final boolean x0;
    public final qjb y0;
    public final boolean z0;

    public ol7(nl7 nl7Var) {
        this.a = nl7Var.a;
        this.b = nl7Var.b;
        this.c = nl7Var.c;
        this.o = nl7Var.d;
        this.X = nl7Var.e;
        this.Y = nl7Var.f;
        this.Z = nl7Var.g;
        this.w0 = nl7Var.h;
        this.x0 = nl7Var.i;
        this.y0 = nl7Var.j;
        this.z0 = nl7Var.k;
        this.A0 = nl7Var.l;
        this.B0 = nl7Var.m;
        this.C0 = nl7Var.n;
        this.D0 = nl7Var.o;
        this.E0 = nl7Var.p;
        this.F0 = nl7Var.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ol7.class != obj.getClass()) {
            return false;
        }
        ol7 ol7Var = (ol7) obj;
        return this.a == ol7Var.a && this.b == ol7Var.b && this.c == ol7Var.c && this.o == ol7Var.o && this.X == ol7Var.X && this.Y == ol7Var.Y && this.Z == ol7Var.Z && this.w0 == ol7Var.w0 && this.x0 == ol7Var.x0 && this.z0 == ol7Var.z0 && this.A0 == ol7Var.A0 && this.B0 == ol7Var.B0 && this.C0 == ol7Var.C0 && this.D0 == ol7Var.D0 && this.E0 == ol7Var.E0 && this.F0 == ol7Var.F0 && this.y0 == ol7Var.y0;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.o), Boolean.valueOf(this.X), Boolean.valueOf(this.Y), Boolean.valueOf(this.Z), Boolean.valueOf(this.w0), Boolean.valueOf(this.x0), this.y0, Boolean.valueOf(this.z0), Integer.valueOf(this.A0), Boolean.valueOf(this.B0), Boolean.valueOf(this.C0), Boolean.valueOf(this.D0), Boolean.valueOf(this.E0), Boolean.valueOf(this.F0));
    }

    public final String toString() {
        return "LocalMediaToolboxViewState{qualityButtonEnable=" + this.a + ", qualityTextVisibility=" + this.b + ", qualityProgressBarVisibility=" + this.c + ", multiSelect=" + this.o + ", videoControlsVisibility=" + this.X + ", videoSeekBarVisibility=" + this.Y + ", cropVisibility=" + this.Z + ", filterVisibility=" + this.w0 + ", editVisibility=" + this.x0 + ", quality=" + this.y0 + ", isNumericCheckButtonEnabled=" + this.z0 + ", numberForNumericCheckButton=" + this.A0 + ", highlightCropButton=" + this.B0 + ", highlightFilterButton=" + this.C0 + ", highlightEditButton=" + this.D0 + ", muteVideo=" + this.E0 + '}';
    }
}
