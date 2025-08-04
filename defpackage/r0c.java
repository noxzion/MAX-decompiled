package defpackage;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.io.JsonEOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class r0c extends jja {
    public static final int c1 = g67.ALLOW_TRAILING_COMMA.b;
    public static final int d1 = g67.ALLOW_NUMERIC_LEADING_ZEROS.b;
    public static final int e1 = g67.ALLOW_NON_NUMERIC_NUMBERS.b;
    public static final int f1 = g67.ALLOW_MISSING_VALUES.b;
    public static final int g1 = g67.ALLOW_SINGLE_QUOTES.b;
    public static final int h1 = g67.ALLOW_UNQUOTED_FIELD_NAMES.b;
    public static final int i1 = g67.ALLOW_COMMENTS.b;
    public static final int j1 = g67.ALLOW_YAML_COMMENTS.b;
    public static final int[] k1 = a22.c;
    public Reader W0;
    public char[] X0;
    public final boolean Y0;
    public final d22 Z0;
    public final int a1;
    public boolean b1;

    public r0c(tn6 tn6Var, int i, d22 d22Var, char[] cArr, int i2, int i3, boolean z) {
        super(tn6Var, i);
        this.W0 = null;
        this.X0 = cArr;
        this.X = i2;
        this.Y = i3;
        this.Z0 = d22Var;
        this.a1 = d22Var.c;
        this.Y0 = z;
    }

    @Override // defpackage.jja
    public final void D0() {
        char[] cArr;
        d22 d22Var;
        super.D0();
        d22 d22Var2 = this.Z0;
        if ((!d22Var2.l) && (d22Var = d22Var2.a) != null && d22Var2.e) {
            c22 c22Var = new c22(d22Var2);
            AtomicReference atomicReference = d22Var.b;
            c22 c22Var2 = (c22) atomicReference.get();
            int i = c22Var2.a;
            int i2 = c22Var.a;
            if (i2 != i) {
                if (i2 > 12000) {
                    c22Var = new c22(new String[64], new b22[32]);
                }
                while (!atomicReference.compareAndSet(c22Var2, c22Var) && atomicReference.get() == c22Var2) {
                }
            }
            d22Var2.l = true;
        }
        if (!this.Y0 || (cArr = this.X0) == null) {
            return;
        }
        this.X0 = null;
        tn6 tn6Var = this.c;
        char[] cArr2 = tn6Var.f;
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw new IllegalArgumentException("Trying to release buffer smaller than original");
        }
        tn6Var.f = null;
        tn6Var.d.b.set(0, cArr);
    }

    public final void S0(int i) throws JsonParseException {
        if (i == 93) {
            int i2 = this.X;
            this.y0 = this.w0;
            this.z0 = i2 - this.x0;
            if (!this.A0.b()) {
                H0('}', i);
                throw null;
            }
            this.A0 = this.A0.c;
            this.b = q67.END_ARRAY;
        }
        if (i == 125) {
            int i3 = this.X;
            this.y0 = this.w0;
            this.z0 = i3 - this.x0;
            if (!this.A0.c()) {
                H0(']', i);
                throw null;
            }
            this.A0 = this.A0.c;
            this.b = q67.END_OBJECT;
        }
    }

    public final char T0() throws JsonParseException {
        if (this.X >= this.Y && !X0()) {
            q67 q67Var = q67.NOT_AVAILABLE;
            F0(" in character escape sequence");
            throw null;
        }
        char[] cArr = this.X0;
        int i = this.X;
        this.X = i + 1;
        char c = cArr[i];
        if (c == '\"' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            z0(c);
            return c;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.X >= this.Y && !X0()) {
                q67 q67Var2 = q67.NOT_AVAILABLE;
                F0(" in character escape sequence");
                throw null;
            }
            char[] cArr2 = this.X0;
            int i4 = this.X;
            this.X = i4 + 1;
            char c2 = cArr2[i4];
            int i5 = a22.i[c2 & 255];
            if (i5 < 0) {
                I0(c2, "expected a hex-digit for character escape sequence");
                throw null;
            }
            i2 = (i2 << 4) | i5;
        }
        return (char) i2;
    }

    public final void U0() throws JsonParseException {
        int i = this.X;
        int i2 = this.Y;
        int[] iArr = k1;
        bfe bfeVar = this.C0;
        if (i < i2) {
            int length = iArr.length;
            while (true) {
                char[] cArr = this.X0;
                char c = cArr[i];
                if (c >= length || iArr[c] == 0) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                } else if (c == '\"') {
                    int i3 = this.X;
                    bfeVar.s(cArr, i3, i - i3);
                    this.X = i + 1;
                    return;
                }
            }
        }
        char[] cArr2 = this.X0;
        int i4 = this.X;
        int i5 = i - i4;
        bfeVar.i = null;
        bfeVar.d = -1;
        bfeVar.e = 0;
        bfeVar.c = null;
        bfeVar.k = null;
        if (bfeVar.b) {
            bfeVar.c();
        } else if (((char[]) bfeVar.j) == null) {
            bfeVar.j = bfeVar.a(i5);
        }
        bfeVar.f = 0;
        bfeVar.g = 0;
        if (bfeVar.d >= 0) {
            bfeVar.u(i5);
        }
        bfeVar.c = null;
        bfeVar.k = null;
        char[] cArr3 = (char[]) bfeVar.j;
        int length2 = cArr3.length;
        int i6 = bfeVar.g;
        int i7 = length2 - i6;
        if (i7 >= i5) {
            System.arraycopy(cArr2, i4, cArr3, i6, i5);
            bfeVar.g += i5;
        } else {
            if (i7 > 0) {
                System.arraycopy(cArr2, i4, cArr3, i6, i7);
                i4 += i7;
                i5 -= i7;
            }
            do {
                bfeVar.i();
                int iMin = Math.min(((char[]) bfeVar.j).length, i5);
                System.arraycopy(cArr2, i4, (char[]) bfeVar.j, 0, iMin);
                bfeVar.g += iMin;
                i4 += iMin;
                i5 -= iMin;
            } while (i5 > 0);
        }
        this.X = i;
        char[] cArrK = bfeVar.k();
        int i8 = bfeVar.g;
        int length3 = iArr.length;
        while (true) {
            if (this.X >= this.Y && !X0()) {
                q67 q67Var = q67.NOT_AVAILABLE;
                F0(": was expecting closing quote for a string value");
                throw null;
            }
            char[] cArr4 = this.X0;
            int i9 = this.X;
            this.X = i9 + 1;
            char cT0 = cArr4[i9];
            if (cT0 < length3 && iArr[cT0] != 0) {
                if (cT0 == '\"') {
                    bfeVar.g = i8;
                    return;
                } else if (cT0 == '\\') {
                    cT0 = T0();
                } else if (cT0 < ' ') {
                    K0(cT0, "string value");
                }
            }
            if (i8 >= cArrK.length) {
                cArrK = bfeVar.j();
                i8 = 0;
            }
            cArrK[i8] = cT0;
            i8++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r12v0 ??, r12v1 ??, r12v4 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final defpackage.q67 V0(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r12v0 ??, r12v1 ??, r12v4 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:401)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:389)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:339)
        */

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.q67 W0(int r10) throws com.fasterxml.jackson.core.JsonParseException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0c.W0(int):q67");
    }

    public final boolean X0() throws IOException {
        Reader reader = this.W0;
        if (reader != null) {
            char[] cArr = this.X0;
            int i = reader.read(cArr, 0, cArr.length);
            if (i > 0) {
                int i2 = this.Y;
                this.Z += i2;
                this.x0 -= i2;
                this.X = 0;
                this.Y = i;
                return true;
            }
            v0();
            if (i == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.Y);
            }
        }
        return false;
    }

    public final void Y0(int i, String str) throws JsonParseException {
        int i2;
        char c;
        int length = str.length();
        if (this.X + length < this.Y) {
            while (this.X0[this.X] == str.charAt(i)) {
                int i3 = this.X + 1;
                this.X = i3;
                i++;
                if (i >= length) {
                    char c2 = this.X0[i3];
                    if (c2 < '0' || c2 == ']' || c2 == '}' || !Character.isJavaIdentifierPart(c2)) {
                        return;
                    }
                    c1(str.substring(0, i), L0());
                    throw null;
                }
            }
            c1(str.substring(0, i), L0());
            throw null;
        }
        int length2 = str.length();
        do {
            if ((this.X >= this.Y && !X0()) || this.X0[this.X] != str.charAt(i)) {
                c1(str.substring(0, i), L0());
                throw null;
            }
            i2 = this.X + 1;
            this.X = i2;
            i++;
        } while (i < length2);
        if ((i2 < this.Y || X0()) && (c = this.X0[this.X]) >= '0' && c != ']' && c != '}' && Character.isJavaIdentifierPart(c)) {
            c1(str.substring(0, i), L0());
            throw null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v13 ??, r10v9 ??, r10v5 ??, r10v4 ??, r10v3 ??, r10v8 ??, r10v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final defpackage.q67 Z0(boolean r9, 
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v13 ??, r10v9 ??, r10v5 ??, r10v4 ??, r10v3 ??, r10v8 ??, r10v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:401)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:389)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:339)
        */

    public final String a1(int i, int i2, int i3) throws JsonParseException {
        char[] cArr = this.X0;
        int i4 = this.X - i;
        bfe bfeVar = this.C0;
        bfeVar.s(cArr, i, i4);
        char[] cArrK = bfeVar.k();
        int i5 = bfeVar.g;
        while (true) {
            if (this.X >= this.Y && !X0()) {
                q67 q67Var = q67.NOT_AVAILABLE;
                F0(" in field name");
                throw null;
            }
            char[] cArr2 = this.X0;
            int i6 = this.X;
            this.X = i6 + 1;
            char cT0 = cArr2[i6];
            if (cT0 <= '\\') {
                if (cT0 == '\\') {
                    cT0 = T0();
                } else if (cT0 <= i3) {
                    if (cT0 == i3) {
                        bfeVar.g = i5;
                        char[] cArrM = bfeVar.m();
                        int i7 = bfeVar.d;
                        return this.Z0.c(cArrM, i7 >= 0 ? i7 : 0, bfeVar.t(), i2);
                    }
                    if (cT0 < ' ') {
                        K0(cT0, "name");
                    }
                }
            }
            i2 = (i2 * 33) + cT0;
            int i8 = i5 + 1;
            cArrK[i5] = cT0;
            if (i8 >= cArrK.length) {
                cArrK = bfeVar.j();
                i5 = 0;
            } else {
                i5 = i8;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053 A[EDGE_INSN: B:25:0x0053->B:47:0x008f BREAK  A[LOOP:0: B:34:0x006c->B:143:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.q67 b1(int r17, boolean r18) throws com.fasterxml.jackson.core.JsonParseException {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0c.b1(int, boolean):q67");
    }

    public final void c1(String str, String str2) throws JsonParseException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.X >= this.Y && !X0()) {
                break;
            }
            char c = this.X0[this.X];
            if (!Character.isJavaIdentifierPart(c)) {
                break;
            }
            this.X++;
            sb.append(c);
            if (sb.length() >= 256) {
                sb.append("...");
                break;
            }
        }
        throw new JsonParseException(this, "Unrecognized token '" + ((Object) sb) + "': was expecting " + str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d1() throws com.fasterxml.jackson.core.JsonParseException {
        /*
            r3 = this;
        L0:
            int r0 = r3.X
            int r1 = r3.Y
            if (r0 < r1) goto L2c
            boolean r0 = r3.X0()
            if (r0 == 0) goto Ld
            goto L2c
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected end-of-input within/between "
            r0.<init>(r1)
            k67 r1 = r3.A0
            java.lang.String r1 = r1.e()
            r0.append(r1)
            java.lang.String r1 = " entries"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.fasterxml.jackson.core.JsonParseException r1 = new com.fasterxml.jackson.core.JsonParseException
            r1.<init>(r3, r0)
            throw r1
        L2c:
            char[] r0 = r3.X0
            int r1 = r3.X
            int r2 = r1 + 1
            r3.X = r2
            char r0 = r0[r1]
            r1 = 32
            if (r0 <= r1) goto L53
            r1 = 47
            if (r0 != r1) goto L42
            r3.g1()
            goto L0
        L42:
            r1 = 35
            if (r0 != r1) goto L52
            int r1 = r3.a
            int r2 = defpackage.r0c.j1
            r1 = r1 & r2
            if (r1 != 0) goto L4e
            goto L52
        L4e:
            r3.h1()
            goto L0
        L52:
            return r0
        L53:
            if (r0 >= r1) goto L0
            r1 = 10
            if (r0 != r1) goto L62
            int r0 = r3.w0
            int r0 = r0 + 1
            r3.w0 = r0
            r3.x0 = r2
            goto L0
        L62:
            r1 = 13
            if (r0 != r1) goto L6a
            r3.e1()
            goto L0
        L6a:
            r1 = 9
            if (r0 != r1) goto L6f
            goto L0
        L6f:
            r3.J0(r0)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0c.d1():int");
    }

    public final void e1() {
        if (this.X < this.Y || X0()) {
            char[] cArr = this.X0;
            int i = this.X;
            if (cArr[i] == '\n') {
                this.X = i + 1;
            }
        }
        this.w0++;
        this.x0 = this.X;
    }

    public final int f1(boolean z) throws JsonParseException {
        while (true) {
            if (this.X >= this.Y && !X0()) {
                F0(" within/between " + this.A0.e() + " entries");
                throw null;
            }
            char[] cArr = this.X0;
            int i = this.X;
            int i2 = i + 1;
            this.X = i2;
            char c = cArr[i];
            if (c > ' ') {
                if (c == '/') {
                    g1();
                } else if (c == '#' && (this.a & j1) != 0) {
                    h1();
                } else {
                    if (z) {
                        return c;
                    }
                    if (c != ':') {
                        I0(c, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z = true;
                }
            } else if (c >= ' ') {
                continue;
            } else if (c == '\n') {
                this.w0++;
                this.x0 = i2;
            } else if (c == '\r') {
                e1();
            } else if (c != '\t') {
                J0(c);
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        F0(" in a comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g1() throws com.fasterxml.jackson.core.JsonParseException {
        /*
            r7 = this;
            int r0 = r7.a
            int r1 = defpackage.r0c.i1
            r0 = r0 & r1
            r1 = 0
            r2 = 47
            if (r0 == 0) goto L8f
            int r0 = r7.X
            int r3 = r7.Y
            java.lang.String r4 = " in a comment"
            if (r0 < r3) goto L1d
            boolean r0 = r7.X0()
            if (r0 == 0) goto L19
            goto L1d
        L19:
            r7.F0(r4)
            throw r1
        L1d:
            char[] r0 = r7.X0
            int r3 = r7.X
            int r5 = r3 + 1
            r7.X = r5
            char r0 = r0[r3]
            if (r0 != r2) goto L2d
            r7.h1()
            goto L66
        L2d:
            r3 = 42
            if (r0 != r3) goto L89
        L31:
            int r0 = r7.X
            int r5 = r7.Y
            if (r0 < r5) goto L3d
            boolean r0 = r7.X0()
            if (r0 == 0) goto L56
        L3d:
            char[] r0 = r7.X0
            int r5 = r7.X
            int r6 = r5 + 1
            r7.X = r6
            char r0 = r0[r5]
            if (r0 > r3) goto L31
            if (r0 != r3) goto L67
            int r0 = r7.Y
            if (r6 < r0) goto L5a
            boolean r0 = r7.X0()
            if (r0 == 0) goto L56
            goto L5a
        L56:
            r7.F0(r4)
            throw r1
        L5a:
            char[] r0 = r7.X0
            int r5 = r7.X
            char r0 = r0[r5]
            if (r0 != r2) goto L31
            int r5 = r5 + 1
            r7.X = r5
        L66:
            return
        L67:
            r5 = 32
            if (r0 >= r5) goto L31
            r5 = 10
            if (r0 != r5) goto L78
            int r0 = r7.w0
            int r0 = r0 + 1
            r7.w0 = r0
            r7.x0 = r6
            goto L31
        L78:
            r5 = 13
            if (r0 != r5) goto L80
            r7.e1()
            goto L31
        L80:
            r5 = 9
            if (r0 != r5) goto L85
            goto L31
        L85:
            r7.J0(r0)
            throw r1
        L89:
            java.lang.String r2 = "was expecting either '*' or '/' for a comment"
            r7.I0(r0, r2)
            throw r1
        L8f:
            java.lang.String r0 = "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)"
            r7.I0(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0c.g1():void");
    }

    public final void h1() throws JsonParseException {
        while (true) {
            if (this.X >= this.Y && !X0()) {
                return;
            }
            char[] cArr = this.X0;
            int i = this.X;
            int i2 = i + 1;
            this.X = i2;
            char c = cArr[i];
            if (c < ' ') {
                if (c == '\n') {
                    this.w0++;
                    this.x0 = i2;
                    return;
                } else if (c == '\r') {
                    e1();
                    return;
                } else if (c != '\t') {
                    J0(c);
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i1() throws com.fasterxml.jackson.core.JsonParseException {
        /*
            r3 = this;
        L0:
            int r0 = r3.X
            int r1 = r3.Y
            if (r0 < r1) goto L11
            boolean r0 = r3.X0()
            if (r0 != 0) goto L11
            r3.y0()
            r3 = -1
            return r3
        L11:
            char[] r0 = r3.X0
            int r1 = r3.X
            int r2 = r1 + 1
            r3.X = r2
            char r0 = r0[r1]
            r1 = 32
            if (r0 <= r1) goto L38
            r1 = 47
            if (r0 != r1) goto L27
            r3.g1()
            goto L0
        L27:
            r1 = 35
            if (r0 != r1) goto L37
            int r1 = r3.a
            int r2 = defpackage.r0c.j1
            r1 = r1 & r2
            if (r1 != 0) goto L33
            goto L37
        L33:
            r3.h1()
            goto L0
        L37:
            return r0
        L38:
            if (r0 == r1) goto L0
            r1 = 10
            if (r0 != r1) goto L47
            int r0 = r3.w0
            int r0 = r0 + 1
            r3.w0 = r0
            r3.x0 = r2
            goto L0
        L47:
            r1 = 13
            if (r0 != r1) goto L4f
            r3.e1()
            goto L0
        L4f:
            r1 = 9
            if (r0 != r1) goto L54
            goto L0
        L54:
            r3.J0(r0)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0c.i1():int");
    }

    public final void j1(int i) throws JsonParseException {
        int i2 = this.X + 1;
        this.X = i2;
        if (i != 9) {
            if (i == 10) {
                this.w0++;
                this.x0 = i2;
            } else if (i == 13) {
                e1();
            } else {
                if (i == 32) {
                    return;
                }
                I0(i, "Expected space separating root-level values");
                throw null;
            }
        }
    }

    public final char k1(String str) throws JsonEOFException {
        if (this.X >= this.Y && !X0()) {
            F0(str);
            throw null;
        }
        char[] cArr = this.X0;
        int i = this.X;
        this.X = i + 1;
        return cArr[i];
    }

    @Override // defpackage.i67
    public final e67 o() {
        return new e67(this.w0, (this.X - this.x0) + 1, -1L, this.Z + this.X, x0());
    }

    @Override // defpackage.i67
    public final String q0() throws JsonParseException {
        q67 q67Var = this.b;
        q67 q67Var2 = q67.VALUE_STRING;
        bfe bfeVar = this.C0;
        if (q67Var == q67Var2) {
            if (this.b1) {
                this.b1 = false;
                U0();
            }
            return bfeVar.g();
        }
        if (q67Var == null) {
            return null;
        }
        int i = q67Var.o;
        return i != 5 ? (i == 6 || i == 7 || i == 8) ? bfeVar.g() : q67Var.a : this.A0.f;
    }

    @Override // defpackage.i67
    public final char[] r0() throws JsonParseException {
        q67 q67Var = this.b;
        if (q67Var == null) {
            return null;
        }
        int i = q67Var.o;
        if (i != 5) {
            if (i != 6) {
                if (i != 7 && i != 8) {
                    return q67Var.b;
                }
            } else if (this.b1) {
                this.b1 = false;
                U0();
            }
            return this.C0.m();
        }
        if (!this.E0) {
            String str = this.A0.f;
            int length = str.length();
            char[] cArr = this.D0;
            if (cArr == null) {
                tn6 tn6Var = this.c;
                if (tn6Var.h != null) {
                    throw new IllegalStateException("Trying to call same allocXxx() method second time");
                }
                char[] cArrA = tn6Var.d.a(3, length);
                tn6Var.h = cArrA;
                this.D0 = cArrA;
            } else if (cArr.length < length) {
                this.D0 = new char[length];
            }
            str.getChars(0, length, this.D0, 0);
            this.E0 = true;
        }
        return this.D0;
    }

    @Override // defpackage.i67
    public final int s0() throws JsonParseException {
        q67 q67Var = this.b;
        if (q67Var == null) {
            return 0;
        }
        int i = q67Var.o;
        if (i == 5) {
            return this.A0.f.length();
        }
        if (i != 6) {
            if (i != 7 && i != 8) {
                return q67Var.b.length;
            }
        } else if (this.b1) {
            this.b1 = false;
            U0();
        }
        return this.C0.t();
    }

    @Override // defpackage.i67
    public final int t0() throws JsonParseException {
        q67 q67Var = this.b;
        if (q67Var == null) {
            return 0;
        }
        int i = q67Var.o;
        if (i != 6) {
            if (i != 7 && i != 8) {
                return 0;
            }
        } else if (this.b1) {
            this.b1 = false;
            U0();
        }
        int i2 = this.C0.d;
        if (i2 >= 0) {
            return i2;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0566  */
    @Override // defpackage.i67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.q67 u0() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0c.u0():q67");
    }

    @Override // defpackage.jja
    public final void v0() throws IOException {
        if (this.W0 != null) {
            if (this.c.c || g67.AUTO_CLOSE_SOURCE.a(this.a)) {
                this.W0.close();
            }
            this.W0 = null;
        }
    }

    public r0c(tn6 tn6Var, int i, Reader reader, d22 d22Var) {
        super(tn6Var, i);
        this.W0 = reader;
        if (tn6Var.f == null) {
            char[] cArrA = tn6Var.d.a(0, 0);
            tn6Var.f = cArrA;
            this.X0 = cArrA;
            this.X = 0;
            this.Y = 0;
            this.Z0 = d22Var;
            this.a1 = d22Var.c;
            this.Y0 = true;
            return;
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }
}
