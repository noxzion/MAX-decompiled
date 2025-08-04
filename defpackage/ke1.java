package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ke1 {
    public static final wia r = new wia("peerid", "WEB_SOCKET");
    public ge1 a;
    public final ac9 b;
    public final cc9 c;
    public final ArrayList d;
    public final List e;
    public final HashMap f;
    public boolean g;
    public float h;
    public xh9 i;
    public wia j;
    public String k;
    public String l;
    public long m;
    public boolean n;
    public boolean o;
    public y41 p;
    public List q;

    public ke1(ge1 ge1Var, wia wiaVar, ac9 ac9Var, cc9 cc9Var) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = Collections.unmodifiableList(arrayList);
        this.f = new HashMap();
        this.h = 1.0f;
        this.i = xh9.a;
        this.q = Collections.emptyList();
        this.a = ge1Var;
        e(wiaVar);
        this.b = ac9Var == null ? new ac9() : ac9Var;
        this.c = cc9Var == null ? new cc9() : cc9Var;
    }

    public final boolean a() {
        je1 je1Var = je1.b;
        List list = this.e;
        return list.contains(je1Var) || list.contains(je1.a);
    }

    public final boolean b() {
        return this.j != null;
    }

    public final boolean c() {
        return d() && this.o;
    }

    public final boolean d() {
        return this.c.e && this.n;
    }

    public final boolean e(wia wiaVar) {
        if (wiaVar == null || TextUtils.isEmpty((CharSequence) wiaVar.a) || Objects.equals(this.j, wiaVar)) {
            return false;
        }
        if (this.j == null) {
            this.m = System.currentTimeMillis();
        }
        this.j = wiaVar;
        wia wiaVar2 = (wia) this.f.get(wiaVar);
        if (wiaVar2 == null) {
            return true;
        }
        this.l = (String) wiaVar2.a;
        this.k = (String) wiaVar2.b;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ke1.class != obj.getClass()) {
            return false;
        }
        ge1 ge1Var = this.a;
        return ge1Var != null && ge1Var.equals(((ke1) obj).a);
    }

    public final int hashCode() {
        return Objects.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallParticipant{");
        sb.append(this.a);
        if (this.j != null || !this.f.isEmpty()) {
            sb.append("|registered");
        }
        wia wiaVar = this.j;
        if (wiaVar != null) {
            sb.append("|accepted(");
            sb.append((String) wiaVar.a);
            sb.append(',');
            sb.append(this.l);
            sb.append('/');
            sb.append(this.k);
            sb.append(')');
        }
        if (this.g) {
            sb.append("|connected");
        }
        sb.append('|');
        sb.append(this.c);
        sb.append('}');
        return sb.toString();
    }
}
