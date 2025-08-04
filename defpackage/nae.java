package defpackage;

import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.content.Context;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.ContactsContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class nae implements moa {
    public String a;
    public final String b;
    public final Context c;
    public final b51 d;
    public final qmc e;
    public final zy9 f;
    public final zz9 g;
    public final a04 h;
    public final g2b i;
    public final g15 j;

    public nae(Context context, b51 b51Var, qmc qmcVar, zy9 zy9Var, zz9 zz9Var, a04 a04Var, g2b g2bVar, g15 g15Var) {
        this.b = context.getString(avb.tt_contact_account_type);
        this.c = context;
        this.d = b51Var;
        this.e = qmcVar;
        this.f = zy9Var;
        this.g = zz9Var;
        this.h = a04Var;
        this.i = g2bVar;
        this.j = g15Var;
    }

    public static Uri b(Uri uri) {
        return uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [nae] */
    @Override // defpackage.moa
    public final void a(ArrayList arrayList) {
        ?? EmptyList;
        List listEmptyList;
        ?? EmptyList2;
        RuntimeException runtimeException;
        xsd xsdVar = new xsd(29);
        if (arrayList == null || arrayList.isEmpty()) {
            EmptyList = Collections.emptyList();
        } else {
            EmptyList = new ArrayList();
            for (Object obj : arrayList) {
                try {
                    if (xsdVar.test(obj)) {
                        EmptyList.add(Long.valueOf(((ioa) obj).Y));
                    }
                } finally {
                }
            }
        }
        di3 di3Var = (di3) this.d.a.getValue();
        if (di3Var != null) {
            listEmptyList = di3Var.k();
        } else {
            udd.r("b51", "contactController is null");
            listEmptyList = Collections.emptyList();
        }
        if (listEmptyList == null || listEmptyList.isEmpty()) {
            EmptyList2 = Collections.emptyList();
        } else {
            EmptyList2 = new ArrayList();
            for (Object obj2 : listEmptyList) {
                try {
                    if (EmptyList.contains(Long.valueOf(((tf3) obj2).o()))) {
                        EmptyList2.add(Long.valueOf(((tf3) obj2).n()));
                    }
                } finally {
                }
            }
        }
        udd.p("nae", "onPhonebookUpdated: phones=%s, serverPhones=%s, contactIds=%s", Integer.valueOf(arrayList.size()), Integer.valueOf(EmptyList.size()), Integer.valueOf(EmptyList2.size()));
        if (EmptyList2.isEmpty()) {
            return;
        }
        f(EmptyList2);
    }

    public final Uri c() {
        return ContactsContract.RawContacts.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", this.a).appendQueryParameter("account_type", this.b).build();
    }

    public final void d(tf3 tf3Var, String str, String str2, String str3) throws RemoteException, OperationApplicationException {
        Context context = this.c;
        ContentResolver contentResolver = context.getContentResolver();
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        ContentProviderOperation.Builder builderWithValue = ContentProviderOperation.newInsert(b(ContactsContract.RawContacts.CONTENT_URI)).withValue("account_name", this.a);
        String str4 = this.b;
        arrayList.add(builderWithValue.withValue("account_type", str4).withValue("sync1", Long.valueOf(tf3Var.n())).build());
        arrayList.add(ContentProviderOperation.newInsert(b(ContactsContract.Settings.CONTENT_URI)).withValue("account_name", this.a).withValue("account_type", str4).withValue("ungrouped_visible", 1).build());
        Uri uri = ContactsContract.Data.CONTENT_URI;
        arrayList.add(ContentProviderOperation.newInsert(b(uri)).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name").withValue("data2", str).withValue("data3", str2).build());
        arrayList.add(ContentProviderOperation.newInsert(b(uri)).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", str3).withValue("data2", 2).build());
        arrayList.add(ContentProviderOperation.newInsert(b(uri)).withValueBackReference("raw_contact_id", 0).withValue("mimetype", context.getString(avb.tt_contact_mimetype)).withValue("data1", Long.valueOf(tf3Var.n())).withValue("data2", Long.valueOf(tf3Var.o())).withValue("data3", tf3Var.d()).build());
        try {
            contentResolver.applyBatch("com.android.contacts", arrayList);
        } catch (Exception e) {
            udd.s("nae", "Exception when add for contact our mime type", e);
            ((r4a) this.j).c(new HandledException(e), true);
        }
    }

    public final void e(Set set) {
        udd.p("nae", "removeContacts: count=%s", Integer.valueOf(set.size()));
        if (set.isEmpty()) {
            return;
        }
        try {
            udd.p("nae", "removeContacts: deleted count=%s", Integer.valueOf(this.c.getContentResolver().delete(c(), set.size() == 0 ? null : String.format("%1$s IN (%2$s)", "sync1", r1g.s(set)), null)));
        } catch (Exception e) {
            udd.s("nae", "removeContacts exception", e);
            ((r4a) this.j).c(new HandledException(e), true);
        }
    }

    public final void f(Collection collection) {
        udd.p("nae", "sync: count=%s", Integer.valueOf(collection.size()));
        if (collection.isEmpty()) {
            return;
        }
        this.e.b(new vr2((Object) this, (Object) collection, false, 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:361:0x035b, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(java.util.Collection r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 1822
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nae.g(java.util.Collection, boolean):void");
    }
}
