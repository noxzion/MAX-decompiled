package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class apa implements Externalizable {
    public boolean B0;
    public boolean D0;
    public boolean F0;
    public boolean H0;
    public boolean J0;
    public boolean L0;
    public boolean N0;
    public boolean P0;
    public boolean R0;
    public boolean T0;
    public boolean V0;
    public boolean X;
    public boolean Z;
    public boolean a;
    public boolean a1;
    public boolean c;
    public boolean c1;
    public boolean e1;
    public boolean g1;
    public boolean i1;
    public boolean o1;
    public boolean x0;
    public boolean z0;
    public bpa b = null;
    public bpa o = null;
    public bpa Y = null;
    public bpa w0 = null;
    public bpa y0 = null;
    public bpa A0 = null;
    public bpa C0 = null;
    public bpa E0 = null;
    public bpa G0 = null;
    public bpa I0 = null;
    public bpa K0 = null;
    public bpa M0 = null;
    public bpa O0 = null;
    public bpa Q0 = null;
    public bpa S0 = null;
    public bpa U0 = null;
    public bpa W0 = null;
    public String X0 = "";
    public int Y0 = 0;
    public String Z0 = "";
    public String b1 = "";
    public String d1 = "";
    public String f1 = "";
    public String h1 = "";
    public String j1 = "";
    public boolean k1 = false;
    public final ArrayList l1 = new ArrayList();
    public final ArrayList m1 = new ArrayList();
    public boolean n1 = false;
    public String p1 = "";
    public boolean q1 = false;

    public void a(String str) {
        this.X0 = str;
    }

    public void b(String str) {
        this.Z0 = str;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        if (objectInput.readBoolean()) {
            bpa bpaVar = new bpa();
            bpaVar.readExternal(objectInput);
            this.a = true;
            this.b = bpaVar;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar2 = new bpa();
            bpaVar2.readExternal(objectInput);
            this.c = true;
            this.o = bpaVar2;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar3 = new bpa();
            bpaVar3.readExternal(objectInput);
            this.X = true;
            this.Y = bpaVar3;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar4 = new bpa();
            bpaVar4.readExternal(objectInput);
            this.Z = true;
            this.w0 = bpaVar4;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar5 = new bpa();
            bpaVar5.readExternal(objectInput);
            this.x0 = true;
            this.y0 = bpaVar5;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar6 = new bpa();
            bpaVar6.readExternal(objectInput);
            this.z0 = true;
            this.A0 = bpaVar6;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar7 = new bpa();
            bpaVar7.readExternal(objectInput);
            this.B0 = true;
            this.C0 = bpaVar7;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar8 = new bpa();
            bpaVar8.readExternal(objectInput);
            this.D0 = true;
            this.E0 = bpaVar8;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar9 = new bpa();
            bpaVar9.readExternal(objectInput);
            this.F0 = true;
            this.G0 = bpaVar9;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar10 = new bpa();
            bpaVar10.readExternal(objectInput);
            this.H0 = true;
            this.I0 = bpaVar10;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar11 = new bpa();
            bpaVar11.readExternal(objectInput);
            this.J0 = true;
            this.K0 = bpaVar11;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar12 = new bpa();
            bpaVar12.readExternal(objectInput);
            this.L0 = true;
            this.M0 = bpaVar12;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar13 = new bpa();
            bpaVar13.readExternal(objectInput);
            this.N0 = true;
            this.O0 = bpaVar13;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar14 = new bpa();
            bpaVar14.readExternal(objectInput);
            this.P0 = true;
            this.Q0 = bpaVar14;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar15 = new bpa();
            bpaVar15.readExternal(objectInput);
            this.R0 = true;
            this.S0 = bpaVar15;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar16 = new bpa();
            bpaVar16.readExternal(objectInput);
            this.T0 = true;
            this.U0 = bpaVar16;
        }
        if (objectInput.readBoolean()) {
            bpa bpaVar17 = new bpa();
            bpaVar17.readExternal(objectInput);
            this.V0 = true;
            this.W0 = bpaVar17;
        }
        a(objectInput.readUTF());
        this.Y0 = objectInput.readInt();
        b(objectInput.readUTF());
        if (objectInput.readBoolean()) {
            String utf = objectInput.readUTF();
            this.a1 = true;
            this.b1 = utf;
        }
        if (objectInput.readBoolean()) {
            String utf2 = objectInput.readUTF();
            this.c1 = true;
            this.d1 = utf2;
        }
        if (objectInput.readBoolean()) {
            String utf3 = objectInput.readUTF();
            this.e1 = true;
            this.f1 = utf3;
        }
        if (objectInput.readBoolean()) {
            String utf4 = objectInput.readUTF();
            this.g1 = true;
            this.h1 = utf4;
        }
        if (objectInput.readBoolean()) {
            String utf5 = objectInput.readUTF();
            this.i1 = true;
            this.j1 = utf5;
        }
        this.k1 = objectInput.readBoolean();
        int i = objectInput.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            yoa yoaVar = new yoa();
            yoaVar.readExternal(objectInput);
            this.l1.add(yoaVar);
        }
        int i3 = objectInput.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            yoa yoaVar2 = new yoa();
            yoaVar2.readExternal(objectInput);
            this.m1.add(yoaVar2);
        }
        this.n1 = objectInput.readBoolean();
        if (objectInput.readBoolean()) {
            String utf6 = objectInput.readUTF();
            this.o1 = true;
            this.p1 = utf6;
        }
        this.q1 = objectInput.readBoolean();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeBoolean(this.a);
        if (this.a) {
            this.b.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.c);
        if (this.c) {
            this.o.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.X);
        if (this.X) {
            this.Y.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.Z);
        if (this.Z) {
            this.w0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.x0);
        if (this.x0) {
            this.y0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.z0);
        if (this.z0) {
            this.A0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.B0);
        if (this.B0) {
            this.C0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.D0);
        if (this.D0) {
            this.E0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.F0);
        if (this.F0) {
            this.G0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.H0);
        if (this.H0) {
            this.I0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.J0);
        if (this.J0) {
            this.K0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.L0);
        if (this.L0) {
            this.M0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.N0);
        if (this.N0) {
            this.O0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.P0);
        if (this.P0) {
            this.Q0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.R0);
        if (this.R0) {
            this.S0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.T0);
        if (this.T0) {
            this.U0.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.V0);
        if (this.V0) {
            this.W0.writeExternal(objectOutput);
        }
        objectOutput.writeUTF(this.X0);
        objectOutput.writeInt(this.Y0);
        objectOutput.writeUTF(this.Z0);
        objectOutput.writeBoolean(this.a1);
        if (this.a1) {
            objectOutput.writeUTF(this.b1);
        }
        objectOutput.writeBoolean(this.c1);
        if (this.c1) {
            objectOutput.writeUTF(this.d1);
        }
        objectOutput.writeBoolean(this.e1);
        if (this.e1) {
            objectOutput.writeUTF(this.f1);
        }
        objectOutput.writeBoolean(this.g1);
        if (this.g1) {
            objectOutput.writeUTF(this.h1);
        }
        objectOutput.writeBoolean(this.i1);
        if (this.i1) {
            objectOutput.writeUTF(this.j1);
        }
        objectOutput.writeBoolean(this.k1);
        ArrayList arrayList = this.l1;
        int size = arrayList.size();
        objectOutput.writeInt(size);
        for (int i = 0; i < size; i++) {
            ((yoa) arrayList.get(i)).writeExternal(objectOutput);
        }
        int size2 = this.m1.size();
        objectOutput.writeInt(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            ((yoa) this.m1.get(i2)).writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.n1);
        objectOutput.writeBoolean(this.o1);
        if (this.o1) {
            objectOutput.writeUTF(this.p1);
        }
        objectOutput.writeBoolean(this.q1);
    }
}
