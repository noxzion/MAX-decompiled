package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class q79 implements e75, vtc {
    public int A0;
    public long B0;
    public int C0;
    public ija D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public boolean I0;
    public i75 J0;
    public o79[] K0;
    public long[][] L0;
    public int M0;
    public long N0;
    public int O0;
    public p69 P0;
    public final ija X;
    public final ija Y;
    public final ArrayDeque Z;
    public final s1e a;
    public final int b;
    public final ija c;
    public final ija o;
    public final huc w0;
    public final ArrayList x0;
    public e8c y0;
    public int z0;

    public q79(int i, s1e s1eVar) {
        this.a = s1eVar;
        this.b = i;
        po5 po5Var = ws6.b;
        this.y0 = e8c.X;
        this.z0 = (i & 4) != 0 ? 3 : 0;
        this.w0 = new huc();
        this.x0 = new ArrayList();
        this.Y = new ija(16);
        this.Z = new ArrayDeque();
        this.c = new ija(pfa.b);
        this.o = new ija(4);
        this.X = new ija();
        this.E0 = -1;
        this.J0 = i75.v;
        this.K0 = new o79[0];
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        if ((this.b & 16) == 0) {
            i75Var = new it4(i75Var, this.a);
        }
        this.J0 = i75Var;
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.Z.clear();
        this.C0 = 0;
        this.E0 = -1;
        this.F0 = 0;
        this.G0 = 0;
        this.H0 = 0;
        if (j == 0) {
            if (this.z0 != 3) {
                this.z0 = 0;
                this.C0 = 0;
                return;
            } else {
                huc hucVar = this.w0;
                hucVar.a.clear();
                hucVar.b = 0;
                this.x0.clear();
                return;
            }
        }
        for (o79 o79Var : this.K0) {
            dpe dpeVar = o79Var.b;
            int iF = oze.f(dpeVar.f, j2, false);
            while (true) {
                if (iF < 0) {
                    iF = -1;
                    break;
                } else if ((dpeVar.g[iF] & 1) != 0) {
                    break;
                } else {
                    iF--;
                }
            }
            if (iF == -1) {
                iF = dpeVar.a(j2);
            }
            o79Var.e = iF;
            fse fseVar = o79Var.d;
            if (fseVar != null) {
                fseVar.b = false;
                fseVar.c = 0;
            }
        }
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        return i(-1, j);
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.N0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:370:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r39, defpackage.le4 r40) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 1718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q79.g(g75, le4):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ttc i(int r21, long r22) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q79.i(int, long):ttc");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d7, code lost:
    
        r9 = r11.q(r28 - 12);
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e3, code lost:
    
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ea, code lost:
    
        if (r1 != 1851878757) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ec, code lost:
    
        r2 = r11.q(r28 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f7, code lost:
    
        if (r1 != 1684108385) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f9, code lost:
    
        r14 = r28;
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fd, code lost:
    
        r11.H(r28 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0202, code lost:
    
        r3 = r30;
        r7 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0207, code lost:
    
        r30 = r3;
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020b, code lost:
    
        if (r9 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x020d, code lost:
    
        if (r2 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0210, code lost:
    
        if (r6 != (-1)) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0213, code lost:
    
        r11.G(r6);
        r11.H(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0225, code lost:
    
        r9 = new defpackage.qz6(r9, r2, r11.q(r14 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0228, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0229, code lost:
    
        r11.G(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x022e, code lost:
    
        r30 = r3;
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0235, code lost:
    
        r2 = 16777215 & r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x023c, code lost:
    
        if (r2 != 6516084) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x023e, code lost:
    
        r9 = defpackage.lp.E(r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0246, code lost:
    
        if (r2 == 7233901) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x024b, code lost:
    
        if (r2 != 7631467) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0252, code lost:
    
        if (r2 == 6516589) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0257, code lost:
    
        if (r2 != 7828084) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x025e, code lost:
    
        if (r2 != 6578553) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0260, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x026a, code lost:
    
        if (r2 != 4280916) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x026c, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0276, code lost:
    
        if (r2 != 7630703) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0278, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0282, code lost:
    
        if (r2 != 6384738) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0284, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x028e, code lost:
    
        if (r2 != 7108978) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0290, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x029a, code lost:
    
        if (r2 != 6776174) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x029c, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02a4, code lost:
    
        if (r2 != 6779504) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02a6, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ae, code lost:
    
        defpackage.ez3.v("Skipped unknown metadata entry: " + defpackage.rx.e(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02c1, code lost:
    
        r11.G(r12);
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02c6, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02ce, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02d6, code lost:
    
        if (r9 == null) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02d8, code lost:
    
        r5.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02db, code lost:
    
        r3 = r30;
        r7 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02e8, code lost:
    
        r11.G(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02eb, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ec, code lost:
    
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02f3, code lost:
    
        if (r5.isEmpty() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02f6, code lost:
    
        r9 = new defpackage.a39(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0341, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0093, code lost:
    
        r11.G(r3);
        r3 = r3 + r14;
        r11.H(r2);
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        r12 = r11.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a1, code lost:
    
        if (r12 >= r3) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
    
        r12 = r11.g() + r12;
        r9 = r11.g();
        r2 = (r9 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b7, code lost:
    
        if (r2 == 169) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        if (r2 != 253) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
    
        r30 = r3;
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c7, code lost:
    
        if (r9 != 1735291493) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c9, code lost:
    
        r1 = defpackage.zo6.a(defpackage.lp.H(r11) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d3, code lost:
    
        if (r1 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
    
        r2 = new defpackage.ofe("TCON", null, defpackage.ws6.n(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e0, code lost:
    
        defpackage.ez3.j0("Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e6, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
    
        r11.G(r12);
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00eb, code lost:
    
        r30 = r3;
        r31 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f6, code lost:
    
        if (r9 != 1684632427) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        r9 = defpackage.lp.G(r9, r11, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fe, code lost:
    
        r11.G(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0102, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0108, code lost:
    
        if (r9 != 1953655662) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010a, code lost:
    
        r9 = defpackage.lp.G(r9, r11, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0114, code lost:
    
        if (r9 != 1953329263) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r9 = defpackage.lp.I(r9, "TBPM", r11, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0122, code lost:
    
        if (r9 != 1668311404) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0124, code lost:
    
        r9 = defpackage.lp.I(r9, "TCMP", r11, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012f, code lost:
    
        if (r9 != 1668249202) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0131, code lost:
    
        r9 = defpackage.lp.F(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0139, code lost:
    
        if (r9 != 1631670868) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013b, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0145, code lost:
    
        if (r9 != 1936682605) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0151, code lost:
    
        if (r9 != 1936679276) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0153, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015d, code lost:
    
        if (r9 != 1936679282) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015f, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0169, code lost:
    
        if (r9 != 1936679265) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016b, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0175, code lost:
    
        if (r9 != 1936679791) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0177, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0181, code lost:
    
        if (r9 != 1920233063) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0183, code lost:
    
        r9 = defpackage.lp.I(r9, "ITUNESADVISORY", r11, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018f, code lost:
    
        if (r9 != 1885823344) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0191, code lost:
    
        r9 = defpackage.lp.I(r9, "ITUNESGAPLESS", r11, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x019e, code lost:
    
        if (r9 != 1936683886) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a0, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ab, code lost:
    
        if (r9 != 1953919848) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ad, code lost:
    
        r9 = defpackage.lp.J(r9, r11, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b8, code lost:
    
        if (r9 != 757935405) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ba, code lost:
    
        r2 = null;
        r9 = null;
        r6 = -1;
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01be, code lost:
    
        r1 = r11.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c0, code lost:
    
        if (r1 >= r12) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c2, code lost:
    
        r28 = r11.g();
        r1 = r11.g();
        r30 = r3;
        r11.H(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01d5, code lost:
    
        if (r1 != 1835360622) goto L101;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x06c0 A[LOOP:13: B:340:0x06bd->B:342:0x06c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x069e A[EDGE_INSN: B:402:0x069e->B:339:0x069e BREAK  A[LOOP:10: B:269:0x055e->B:338:0x0694], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(long r35) {
        /*
            Method dump skipped, instructions count: 1879
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q79.j(long):void");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        e8c e8cVarN;
        dld dldVarN = mt0.N(g75Var, false, (this.b & 2) != 0);
        if (dldVarN != null) {
            e8cVarN = ws6.n(dldVarN);
        } else {
            po5 po5Var = ws6.b;
            e8cVarN = e8c.X;
        }
        this.y0 = e8cVarN;
        return dldVarN == null;
    }

    @Override // defpackage.e75
    public final List o() {
        return this.y0;
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
