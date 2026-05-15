package com.manekelsa.data.repository;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class FirebaseWorkerRepository_Factory implements Factory<FirebaseWorkerRepository> {
  private final Provider<FirebaseAuth> authProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseDatabase> databaseProvider;

  private final Provider<FirebaseStorage> storageProvider;

  public FirebaseWorkerRepository_Factory(Provider<FirebaseAuth> authProvider,
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseDatabase> databaseProvider,
      Provider<FirebaseStorage> storageProvider) {
    this.authProvider = authProvider;
    this.firestoreProvider = firestoreProvider;
    this.databaseProvider = databaseProvider;
    this.storageProvider = storageProvider;
  }

  @Override
  public FirebaseWorkerRepository get() {
    return newInstance(authProvider.get(), firestoreProvider.get(), databaseProvider.get(), storageProvider.get());
  }

  public static FirebaseWorkerRepository_Factory create(Provider<FirebaseAuth> authProvider,
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseDatabase> databaseProvider,
      Provider<FirebaseStorage> storageProvider) {
    return new FirebaseWorkerRepository_Factory(authProvider, firestoreProvider, databaseProvider, storageProvider);
  }

  public static FirebaseWorkerRepository newInstance(FirebaseAuth auth, FirebaseFirestore firestore,
      FirebaseDatabase database, FirebaseStorage storage) {
    return new FirebaseWorkerRepository(auth, firestore, database, storage);
  }
}
