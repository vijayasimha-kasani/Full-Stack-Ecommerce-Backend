package com.Store.Ecommerce.project.config;

import com.Store.Ecommerce.project.entity.Country;
import com.Store.Ecommerce.project.entity.Product;
import com.Store.Ecommerce.project.entity.ProductCategory;
import com.Store.Ecommerce.project.entity.State;
import jakarta.persistence.EntityManager;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Configuration
public class MyDataRestConfig implements RepositoryRestConfigurer {

    private EntityManager entityManager;

    @Autowired
    public MyDataRestConfig(EntityManager theEntityManager){
        this.entityManager=theEntityManager;
    }

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        HttpMethod[] theUnSupportedActions={HttpMethod.POST,HttpMethod.DELETE,HttpMethod.PUT};

        //disable the HTTP methods for product:POST,PUT,DELETE
        disableHttpMethods(Product.class,config, theUnSupportedActions);

        //disable the HTTP methods for productCategory:POST,PUT,DELETE
        disableHttpMethods(ProductCategory.class,config, theUnSupportedActions);

        //disable the HTTP methods for country:POST,PUT,DELETE
        disableHttpMethods(Country.class,config, theUnSupportedActions);

        //disable the HTTP methods for state:POST,PUT,DELETE
        disableHttpMethods(State.class,config, theUnSupportedActions);

        //call an internal helper method
        exposeIds(config);
    }

    private static void disableHttpMethods(Class theClass,RepositoryRestConfiguration config, HttpMethod[] theUnSupportedActions) {
        config.getExposureConfiguration()
                .forDomainType(theClass)
                .withItemExposure(((metdata, httpMethods) -> httpMethods.disable(theUnSupportedActions)))
                .withCollectionExposure((metadata, httpMethods) -> httpMethods.disable(theUnSupportedActions));
    }

    //exposing the ids for our entities using the spring DATA REST
    private void exposeIds(RepositoryRestConfiguration config) {
        //expose entity ids

        // -get a list of all entity classes from the entity manager
        Set<EntityType<?>> entities=entityManager.getMetamodel().getEntities();

        //-create an array of the entity types
        List<Class> entityClasses=new ArrayList<>();

        //-get  the entity types for the entities
        for(EntityType tempEntityType:entities){
            entityClasses.add(tempEntityType.getJavaType());
        }

        //- expose the entity ids for the array of entity/domain types
        Class[] domainTypes = entityClasses.toArray(new Class[0]);
        config.exposeIdsFor(domainTypes);
    }
}
