package com.metaverse.msme.mongo.repository;

import com.metaverse.msme.mongo.document.EnterpriseMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnterpriseMasterRepository extends MongoRepository<EnterpriseMaster, String> {

    List<EnterpriseMaster> findByUnitNameDuplicateAndMasterUnitNameIgnoreCase(
            Boolean unitNameDuplicate,
            String masterUnitName);

    List<EnterpriseMaster> findByMasterUnitNameIgnoreCase(
            String masterUnitName);
}
