package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class dp4 {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public volatile gt0 e;
    public final Object f;

    public dp4(File file) {
        this.a = file;
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IllegalStateException(("File " + file + " not in directory").toString());
        }
        this.b = parentFile;
        this.c = ng5.N(parentFile, file.getName() + ".tmp");
        this.d = ng5.N(parentFile, file.getName() + ".taken");
        this.e = bp4.h;
        this.f = new Object();
    }

    public final void a(List list) {
        List listB;
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f) {
            gt0 gt0Var = this.e;
            if ((gt0Var instanceof cp4) && list == ((List) ((cp4) gt0Var).h.get())) {
                this.b.mkdirs();
                this.d.renameTo(this.a);
                this.e = new ap4(list);
                return;
            }
            gt0 gt0Var2 = this.e;
            if (gt0Var2 instanceof bp4) {
                listB = b();
            } else if (gt0Var2 instanceof ap4) {
                listB = ((ap4) gt0Var2).h;
            } else {
                if (!(gt0Var2 instanceof cp4)) {
                    throw new NoWhenBranchMatchedException();
                }
                listB = hw4.a;
            }
            List listT = cqc.t(listB, list);
            c(listT);
            this.e = new ap4(listT);
        }
    }

    public final List b() {
        File file = this.a;
        boolean zExists = file.exists();
        hw4 hw4Var = hw4.a;
        if (!zExists) {
            return hw4Var;
        }
        try {
            JSONArray jSONArray = new JSONArray(ng5.M(file));
            lg7 lg7VarC = hwf.c();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                lg7VarC.add(new fp4(jSONObject.getString("event"), jSONObject.getString("reason"), jSONObject.getInt(NewHtcHomeBadger.COUNT)));
            }
            return hwf.a(lg7VarC);
        } catch (IOException unused) {
            Objects.toString(file);
            return hw4Var;
        } catch (JSONException unused2) {
            Objects.toString(file);
            try {
                h2g.h(file);
            } catch (IOException unused3) {
                Objects.toString(file);
            }
            return hw4Var;
        }
    }

    public final void c(List list) throws JSONException {
        File file = this.c;
        File file2 = this.a;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fp4 fp4Var = (fp4) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", fp4Var.a);
            jSONObject.put("reason", fp4Var.b);
            jSONObject.put(NewHtcHomeBadger.COUNT, fp4Var.c);
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        try {
            h2g.t(this.b);
            ng5.O(file, string);
            h2g.y(file, file2);
        } catch (IOException unused) {
            Objects.toString(file2);
            try {
                h2g.h(file2);
            } catch (IOException unused2) {
                Objects.toString(file2);
            }
        }
    }

    public final List d() {
        List listB;
        gt0 gt0Var = this.e;
        if ((!(gt0Var instanceof ap4) || !((ap4) gt0Var).h.isEmpty()) && !(gt0Var instanceof cp4)) {
            synchronized (this.f) {
                try {
                    gt0 gt0Var2 = this.e;
                    if (gt0Var2 instanceof bp4) {
                        listB = b();
                    } else {
                        if (!(gt0Var2 instanceof ap4)) {
                            if (!(gt0Var2 instanceof cp4)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            return hw4.a;
                        }
                        listB = ((ap4) gt0Var2).h;
                    }
                    if (!listB.isEmpty()) {
                        this.a.renameTo(this.d);
                        this.e = new cp4(listB);
                    } else {
                        this.e = new ap4(hw4.a);
                    }
                    return listB;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return hw4.a;
    }
}
