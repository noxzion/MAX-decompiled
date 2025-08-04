package androidx.work.impl;

import defpackage.b04;
import defpackage.b2b;
import defpackage.buf;
import defpackage.d4e;
import defpackage.d9a;
import defpackage.duf;
import defpackage.e9a;
import defpackage.j8e;
import defpackage.lga;
import defpackage.ope;
import defpackage.otf;
import defpackage.oyb;
import defpackage.q07;
import defpackage.qe4;
import defpackage.qtf;
import defpackage.rtf;
import defpackage.sh;
import defpackage.stf;
import defpackage.tdc;
import defpackage.y39;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile buf m;
    public volatile qe4 n;
    public volatile duf o;
    public volatile j8e p;
    public volatile otf q;
    public volatile stf r;
    public volatile b2b s;

    @Override // defpackage.aec
    public final q07 e() {
        return new q07(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // defpackage.aec
    public final d4e f(b04 b04Var) {
        return b04Var.c.c(new lga(b04Var.a, b04Var.b, new ope(b04Var, new e9a(this), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e"), false, false));
    }

    @Override // defpackage.aec
    public final List g() {
        return Arrays.asList(new y39(13, 14, 19), new d9a(2));
    }

    @Override // defpackage.aec
    public final Set i() {
        return new HashSet();
    }

    @Override // defpackage.aec
    public final Map j() {
        HashMap map = new HashMap();
        map.put(buf.class, Collections.emptyList());
        map.put(qe4.class, Collections.emptyList());
        map.put(duf.class, Collections.emptyList());
        map.put(j8e.class, Collections.emptyList());
        map.put(otf.class, Collections.emptyList());
        map.put(stf.class, Collections.emptyList());
        map.put(b2b.class, Collections.emptyList());
        map.put(oyb.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final qe4 t() {
        qe4 qe4Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new qe4(this);
                }
                qe4Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qe4Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final b2b u() {
        b2b b2bVar;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new b2b(this);
                }
                b2bVar = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b2bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final j8e v() {
        j8e j8eVar;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    j8e j8eVar2 = new j8e();
                    j8eVar2.a = this;
                    j8eVar2.b = new sh(this, 25);
                    j8eVar2.c = new tdc(this, 10);
                    j8eVar2.o = new tdc(this, 11);
                    this.p = j8eVar2;
                }
                j8eVar = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j8eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final otf w() {
        otf otfVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    otf otfVar2 = new otf();
                    otfVar2.a = this;
                    otfVar2.b = new sh(this, 29);
                    this.q = otfVar2;
                }
                otfVar = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return otfVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final stf x() {
        stf stfVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    stf stfVar2 = new stf();
                    stfVar2.a = this;
                    stfVar2.b = new qtf(this, 0);
                    stfVar2.c = new tdc(this, 29);
                    stfVar2.o = new rtf(this, 0);
                    this.r = stfVar2;
                }
                stfVar = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return stfVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final buf y() {
        buf bufVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new buf(this);
                }
                bufVar = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bufVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final duf z() {
        duf dufVar;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new duf(this);
                }
                dufVar = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dufVar;
    }
}
